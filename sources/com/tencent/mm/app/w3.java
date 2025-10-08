package com.tencent.mm.app;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public class w3 implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicInteger f51227d = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, "MMCrashANRThread-" + this.f51227d.getAndIncrement());
    }
}
