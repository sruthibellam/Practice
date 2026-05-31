package com.example.digitconverter;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ConerterController {
    private String words;
    static Map<String, Integer> numMap=new HashMap<>();
    static
    {
        numMap.put("zero",0);
        numMap.put("one",1);
        numMap.put("two",2);
        numMap.put("three",3);
        numMap.put("four",4);
        numMap.put("five",5);
        numMap.put("six",6);
        numMap.put("seven",7);
        numMap.put("eight",8);
        numMap.put("nine",9);
        numMap.put("ten",10);
        numMap.put("eleven",11);
        numMap.put("twelve",12);
        numMap.put("thirteen",13);
        numMap.put("fourteen",14);
        numMap.put("fifteen",15);
        numMap.put("sixteen",16);
        numMap.put("seventeen",17);
        numMap.put("eighteen",18);
        numMap.put("nineteen",19);
        numMap.put("twenty",20);
        numMap.put("thirty",30);
        numMap.put("forty",40);
        numMap.put("thousand",1000);
        numMap.put("million",2000);
    }
    @GetMapping("/api/test/{words}")
    public Integer fillwords(@PathVariable String words) {
        this.words = words;
        int t=0,x=1;


        String[] s = words.split(" ");
        for(int i=0;i<s.length;i++)
        {
            String lower= s[i].toLowerCase().trim();
            if(numMap.containsKey(lower))
            {
                return numMap.get(lower);
            }else{
                //invalid
                return -1;
            }
        }
        return -1;// default
    }

}
