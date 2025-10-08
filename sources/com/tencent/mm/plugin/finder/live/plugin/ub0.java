package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class ub0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ xb0 f108516d;

    public ub0(xb0 xb0Var) {
        this.f108516d = xb0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Float f16 = (Float) obj;
        if (f16 != null) {
            float fFloatValue = f16.floatValue();
            xb0 xb0Var = this.f108516d;
            com.tencent.mm.sdk.platformtools.m2.j(xb0Var.f108984s, "initPlugin scrollAlphaData data:" + fFloatValue, null);
            xb0Var.f108981p.setAlpha(fFloatValue);
        }
    }
}
