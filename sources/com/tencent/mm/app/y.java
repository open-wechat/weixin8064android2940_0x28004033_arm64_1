package com.tencent.mm.app;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class y extends et4.a {
    public y() {
        super(b0.f50648d);
    }

    @Override // et4.a, androidx.lifecycle.o
    public void a(androidx.lifecycle.x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        super.a(observer);
        StringBuilder sb6 = new StringBuilder("addObserver totalCount:");
        ConcurrentHashMap concurrentHashMap = this.f223942d;
        sb6.append(concurrentHashMap != null ? Integer.valueOf(concurrentHashMap.size()) : null);
        sb6.append(" observer:");
        sb6.append(observer);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mvvm.ApplicationLifecycleRegistry", sb6.toString(), null);
    }

    @Override // et4.a, androidx.lifecycle.o
    public void c(androidx.lifecycle.x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        super.c(observer);
        StringBuilder sb6 = new StringBuilder("removeObserver totalCount:");
        ConcurrentHashMap concurrentHashMap = this.f223942d;
        sb6.append(concurrentHashMap != null ? Integer.valueOf(concurrentHashMap.size()) : null);
        sb6.append(" observer:");
        sb6.append(observer);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mvvm.ApplicationLifecycleRegistry", sb6.toString(), null);
    }
}
