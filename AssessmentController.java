package com.rtrwh.RTRWH_AR_Project;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/assessment")
@CrossOrigin(origins = "*")
public class AssessmentController {

    @Autowired
    private AssessmentRepository repository;

    @PostMapping("/save")
    public String saveAssessment(@RequestBody Assessment assessment) {
        repository.save(assessment);
        return "Assessment saved successfully!";
    }

    @GetMapping("/all")
    public List<Assessment> getAllAssessments() {
        return repository.findAll();
    }

    @GetMapping("/test")
    public String test() {
        return "Assessment Controller is Working!";
    }
}