package com.pw.java8.java8.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/java8")
public class StudentController {
	
	@PostMapping("/counting")
	public  Map<String, Long> getCount(@RequestBody List<String> str){
		
		Map<String, Long> collect = str.stream().collect(Collectors.groupingBy(w -> w, Collectors.counting()));
		 return collect;
		
	}

}
