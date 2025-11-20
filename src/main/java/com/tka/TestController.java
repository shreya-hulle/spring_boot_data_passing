package com.tka;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.model.Employee;



@RestController
public class TestController {

	//localhost:8080/check-balance/12345
	@RequestMapping("/check-balance/{accNumber}/{name}")
	public String test(@PathVariable int accNumber, @PathVariable String name ) {
		
		System.out.println(accNumber);
		System.out.println(name);
		return "test successful";
	}
	
	@RequestMapping("/deposite")
	public String welcome(@RequestParam int accNumber, @RequestParam int amount ) {
		System.out.println(accNumber);
		System.out.println(amount);
		return "welcome";
	}
	
	@RequestMapping(value="/register", method=RequestMethod.POST)
	public Object registerEmployee(@RequestBody Employee employee) {
		System.out.println(employee);
		return employee;
	}
}
