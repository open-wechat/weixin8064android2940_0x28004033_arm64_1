package com.tencent.mm.plugin.expansions;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class n implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0.a f94223d;

    public n(ExpansionsGlobal$CP expansionsGlobal$CP, o0.a aVar) {
        this.f94223d = aVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws InterruptedException, TimeoutException {
        boolean z16;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        while (true) {
            synchronized (i0.f94206a) {
                z16 = i0.f94208c != null;
            }
            if (z16) {
                if (i0.d()) {
                    m2.j("MicroMsg.exp.ExpansionsGlobal", "expansions is ready", null);
                    this.f94223d.apply(1);
                } else {
                    i0.c(new m(this));
                }
                return null;
            }
            m2.j("MicroMsg.exp.ExpansionsGlobal", "expansions not ready for global, just wait", null);
            if (atomicInteger.getAndIncrement() >= 3) {
                throw new TimeoutException("wait for global timeout");
            }
            Thread.sleep(1000L);
        }
    }
}
