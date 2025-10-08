package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class k80 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ q80 f107140d;

    public k80(q80 q80Var) {
        this.f107140d = q80Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.w6 w6Var = (zd2.w6) obj;
        if (w6Var != null) {
            q80 q80Var = this.f107140d;
            q80Var.u1();
            q80Var.A1(w6Var.f444302b, w6Var.f444303c, w6Var.f444304d);
            q80Var.f3734d.setAlpha(1.0f);
            if (!((zd2.f6) q80Var.P0(zd2.f6.class)).f443777f || ((zd2.v0) q80Var.P0(zd2.v0.class)).Q) {
                q80.s1(q80Var);
            }
        }
    }
}
