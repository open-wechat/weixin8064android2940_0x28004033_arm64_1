package com.tencent.mm.ipcinvoker;

import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes11.dex */
public class p0 implements RejectedExecutionHandler {
    public p0(q0 q0Var) {
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        af0.c.c("IPC.ExecutorServiceCreatorImpl", "on rejectedExecution(r : %s)", runnable);
    }
}
