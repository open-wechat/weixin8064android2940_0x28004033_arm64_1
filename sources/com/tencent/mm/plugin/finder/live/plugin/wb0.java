package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class wb0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ xb0 f108849d;

    public wb0(xb0 xb0Var) {
        this.f108849d = xb0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        v40 v40Var;
        xb0 xb0Var = this.f108849d;
        if (xb0Var.v0() && (v40Var = (v40) xb0Var.W0(v40.class)) != null) {
            xb0Var.f3734d.post(new sb0(xb0Var, v40Var));
        }
    }
}
