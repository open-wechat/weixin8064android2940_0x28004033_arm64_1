package io.flutter.util;

import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public class ImmediateExecutor implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
