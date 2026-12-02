package woodspring.springalpha.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/alpha")
public class AlphaController {
private static Logger logger = LoggerFactory.getLogger(AlphaController.class);

    @GetMapping("/{theStrings}")
    public List<String> getAlpha(@PathVariable String theStrings) {
        String[] strings = theStrings.split(",");
        logger.info("in Strring:"+ Arrays.asList(strings));
        Collections.reverse(Arrays.asList(strings));
        List<String> retStrings = Arrays.stream( strings).map( item -> { return new StringBuilder( item).reverse().toString();}).toList();
        logger.info("retStrings: "+ retStrings);
        return retStrings;
    }
}
