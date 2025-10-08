package com.tencent.mm.plugin.appbrand.launching;

import java.util.LinkedList;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class pa implements Executor {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f80013d = new LinkedList();

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        de5.c cVarJ;
        kotlin.jvm.internal.o.d(runnable);
        com.tencent.mm.plugin.appbrand.utils.a5 a5Var = runnable instanceof com.tencent.mm.plugin.appbrand.utils.a5 ? (com.tencent.mm.plugin.appbrand.utils.a5) runnable : null;
        String str = a5Var != null ? ((com.tencent.mm.plugin.appbrand.utils.m) a5Var).f85258e : null;
        if (str == null || str.length() == 0) {
            rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
            t0Var.getClass();
            cVarJ = t0Var.j(runnable, 0L);
        } else {
            rd5.t0 t0Var2 = (rd5.t0) rd5.t0.f344539d;
            t0Var2.getClass();
            cVarJ = t0Var2.k(runnable, 0L, str);
        }
        this.f80013d.add(cVarJ);
    }
}
