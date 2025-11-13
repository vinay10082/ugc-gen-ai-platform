package com.ugc.genai.platform.UGCPlatfrom;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    @GetMapping("/")
    public String print() {
        return "Hello world from Vinay!!";
    }
}
