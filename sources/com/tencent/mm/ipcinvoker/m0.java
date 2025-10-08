package com.tencent.mm.ipcinvoker;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes11.dex */
public class m0 implements ThreadFactory {

    /* renamed from: d */
    public int f64372d = 0;

    /* renamed from: e */
    public final /* synthetic */ q0 f64373e;

    public m0(q0 q0Var) {
        this.f64373e = q0Var;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        StringBuilder sb6 = new StringBuilder("IPCThreadPool#Thread-");
        int i16 = this.f64372d;
        this.f64372d = i16 + 1;
        sb6.append(i16);
        String string = sb6.toString();
        Thread thread = new Thread(new l0(this, runnable), string);
        af0.c.b("IPC.ExecutorServiceCreatorImpl", "newThread(thread : %s)", string);
        return thread;
    }
}
