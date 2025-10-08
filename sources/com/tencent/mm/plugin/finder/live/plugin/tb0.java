package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class tb0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ xb0 f108403d;

    public tb0(xb0 xb0Var) {
        this.f108403d = xb0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.w6 w6Var = (zd2.w6) obj;
        if (w6Var != null) {
            xb0 xb0Var = this.f108403d;
            com.tencent.mm.sdk.platformtools.m2.j(xb0Var.f108984s, "initPlugin onPageSelect", null);
            xb0Var.w1(((zd2.v0) xb0Var.P0(zd2.v0.class)).M6(), false);
            xb0Var.u1(w6Var.f444302b, w6Var.f444303c, w6Var.f444304d);
            if (((zd2.w) xb0Var.P0(zd2.w.class)).B3()) {
                return;
            }
            xb0Var.f108981p.setAlpha(1.0f);
        }
    }
}
