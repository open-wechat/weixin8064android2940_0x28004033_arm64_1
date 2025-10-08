package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class a6 implements Executor {

    /* renamed from: d */
    public static final a6 f79613d = new a6();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        kotlin.jvm.internal.o.d(runnable);
        com.tencent.mm.plugin.appbrand.utils.a5 a5Var = runnable instanceof com.tencent.mm.plugin.appbrand.utils.a5 ? (com.tencent.mm.plugin.appbrand.utils.a5) runnable : null;
        String str = a5Var != null ? ((com.tencent.mm.plugin.appbrand.utils.m) a5Var).f85258e : null;
        if (str == null || str.length() == 0) {
            ((rd5.t0) rd5.t0.f344539d).g(runnable);
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(runnable, str);
        }
    }
}
