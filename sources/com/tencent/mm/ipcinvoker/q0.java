package com.tencent.mm.ipcinvoker;

import android.os.HandlerThread;

/* loaded from: classes11.dex */
public class q0 implements te0.b {

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f64394a;

    public q0() {
        HandlerThread handlerThread = new HandlerThread("IPCThreadPool#InnerWorkerThread-" + hashCode());
        handlerThread.start();
        af0.c.b("IPC.ExecutorServiceCreatorImpl", "createHandlerThread(hash : %d)", Integer.valueOf(handlerThread.hashCode()));
        this.f64394a = handlerThread;
    }
}
