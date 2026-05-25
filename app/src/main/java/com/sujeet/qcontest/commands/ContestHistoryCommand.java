package com.crio.qcontest.commands;

import java.util.List;

import com.crio.qcontest.entities.Contestant;
import com.crio.qcontest.entities.Question;
import com.crio.qcontest.services.ContestService;

public class ContestHistoryCommand implements ICommand {

    private final ContestService contestService;

    public ContestHistoryCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    @Override
    public void invoke(List<String> tokens) {
        Long contestId = Long.parseLong(tokens.get(1));

        List<Contestant> contestants = contestService.contestHistory(contestId);
        
        for(Contestant contestant : contestants){
            String userName = contestant.getUser().getName();
            Integer totalScore = contestant.getTotalScore();

            List<Question> questions = contestant.getSolvedQuestions();
            StringBuilder questionId = new StringBuilder();

            for(int i=0; i<questions.size(); i++){
                questionId.append(questions.get(i).getId());
                if(i!=questions.size()-1){
                    questionId.append(", ");
                }
            }
        System.out.println(userName + " : " + totalScore + " [" + questionId + "]");
        }
    }
    
}
