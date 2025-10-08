package com.tencent.mm.plugin.appbrand.report.model;

import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public class z extends rd5.f {
    @Override // rd5.f
    public void b(Runnable runnable, Throwable th6) {
        if (runnable instanceof c0) {
            ((ConcurrentLinkedQueue) e0.f82846c.f82843a).offer((c0) runnable);
        }
    }
}
