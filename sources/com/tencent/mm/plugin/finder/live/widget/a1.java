package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public abstract class a1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final androidx.lifecycle.y f111202d;

    /* renamed from: e */
    public final androidx.lifecycle.j0 f111203e;

    public a1(androidx.lifecycle.y owner) {
        kotlin.jvm.internal.o.g(owner, "owner");
        this.f111202d = owner;
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0();
        this.f111203e = j0Var;
        j0Var.observe(owner, this);
    }

    public androidx.lifecycle.j0 a() {
        androidx.lifecycle.j0 j0Var = this.f111203e;
        if (!j0Var.hasObservers()) {
            StringBuilder sb6 = new StringBuilder("getViewData reobserve: ");
            androidx.lifecycle.y yVar = this.f111202d;
            sb6.append(yVar);
            com.tencent.mm.sdk.platformtools.m2.j("BaseLiveDataViewWidget", sb6.toString(), null);
            j0Var.observe(yVar, this);
        }
        return j0Var;
    }
}
