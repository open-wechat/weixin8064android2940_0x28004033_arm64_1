package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes4.dex */
public final class v4 implements androidx.lifecycle.y, c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f85336d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.b0 f85337e;

    public v4(int i16, c65.c lifecycleKeeper) {
        kotlin.jvm.internal.o.g(lifecycleKeeper, "lifecycleKeeper");
        this.f85336d = "MicroMsg.VendingLifecycleAdapter#" + i16;
        androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0(this);
        this.f85337e = b0Var;
        lifecycleKeeper.keep(this);
        b0Var.i(androidx.lifecycle.n.CREATED);
    }

    @Override // c65.a
    public void dead() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f85336d, "dead", null);
        this.f85337e.i(androidx.lifecycle.n.DESTROYED);
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f85337e;
    }
}
