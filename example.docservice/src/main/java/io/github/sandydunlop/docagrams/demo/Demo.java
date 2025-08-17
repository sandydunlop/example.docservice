package io.github.sandydunlop.docagrams.demo;

import io.github.sandydunlop.markista.core.Context;
import io.github.sandydunlop.markista.model.Api;
import io.github.sandydunlop.markista.spi.DocService;

public class Demo implements DocService {
    public Demo() {
        // Nothing to see here
    }

    @Override
    public boolean replacesDefault() {
        return false;
    }

    @Override
    public boolean start(Api api, Context context) {
        System.out.println("Example: Start");
        return true;
    }

    @Override
    public boolean finish() {
        System.out.println("Example: Finish");
        return true;
    }
}
