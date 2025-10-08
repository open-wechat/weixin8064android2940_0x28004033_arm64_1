package com.tencent.mm.feature.performance;

import java.util.Objects;

/* loaded from: classes6.dex */
public class h2 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f63637b = new h2$$a();

    public h2(c2 c2Var) {
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        ((rd5.t0) rd5.t0.f344539d).A("ThreadWatchDog.BgDump");
        rd5.u0 u0Var = rd5.t0.f344539d;
        Runnable runnable = this.f63637b;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        Objects.requireNonNull(runnable);
        t0Var.t(runnable, 30000L, "ThreadWatchDog.BgDump");
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        ((rd5.t0) rd5.t0.f344539d).A("ThreadWatchDog.BgDump");
    }
}
