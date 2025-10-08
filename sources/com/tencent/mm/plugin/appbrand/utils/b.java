package com.tencent.mm.plugin.appbrand.utils;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f85152d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f85152d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedBlockingQueue linkedBlockingQueue;
        a aVar;
        c cVar = this.f85152d;
        AtomicInteger atomicInteger = cVar.f85159f;
        atomicInteger.decrementAndGet();
        do {
            linkedBlockingQueue = cVar.f85158e;
            aVar = (a) linkedBlockingQueue.poll();
            if ((aVar != null) && !cVar.c(aVar)) {
                break;
            }
        } while (!linkedBlockingQueue.isEmpty());
        if (aVar != null) {
            cVar.a(aVar);
        }
        if (atomicInteger.get() == 0 && linkedBlockingQueue.isEmpty()) {
            cVar.d();
        }
        return oh5.f0.f319900a;
    }
}
