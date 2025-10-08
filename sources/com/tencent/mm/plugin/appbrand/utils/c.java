package com.tencent.mm.plugin.appbrand.utils;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: d */
    public final int f85157d;

    /* renamed from: e */
    public final LinkedBlockingQueue f85158e = new LinkedBlockingQueue();

    /* renamed from: f */
    public final AtomicInteger f85159f = new AtomicInteger(0);

    public c(int i16) {
        this.f85157d = i16;
    }

    public final void a(a aVar) {
        do {
            AtomicInteger atomicInteger = this.f85159f;
            int iIncrementAndGet = atomicInteger.incrementAndGet();
            int i16 = this.f85157d;
            if (iIncrementAndGet <= i16) {
                e(aVar, new b(this));
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = this.f85158e;
            linkedBlockingQueue.offer(aVar);
            if (atomicInteger.decrementAndGet() >= i16) {
                return;
            } else {
                aVar = (a) linkedBlockingQueue.poll();
            }
        } while (aVar != null);
    }

    public final void b(a task) {
        kotlin.jvm.internal.o.g(task, "task");
        a(task);
    }

    public boolean c(a task) {
        kotlin.jvm.internal.o.g(task, "task");
        return false;
    }

    public void d() {
    }

    public abstract void e(a aVar, di5.a aVar2);
}
