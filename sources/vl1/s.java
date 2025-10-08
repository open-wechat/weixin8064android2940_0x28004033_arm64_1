package vl1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class s implements ThreadFactory {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicInteger f384271d = new AtomicInteger();

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        Thread thread = new Thread(r16);
        thread.setName("CalcWx-" + this.f384271d.getAndIncrement());
        return thread;
    }
}
