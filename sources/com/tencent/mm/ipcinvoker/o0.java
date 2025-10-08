package com.tencent.mm.ipcinvoker;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public class o0 extends ScheduledThreadPoolExecutor {
    public o0(q0 q0Var, int i16, ThreadFactory threadFactory) {
        super(i16, threadFactory);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        super.execute(new n0(this, runnable));
    }
}
