package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class lj implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107336d;

    public lj(rk rkVar) {
        this.f107336d = rkVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.i2 i2Var = (zd2.i2) obj;
        rk rkVar = this.f107336d;
        com.tencent.mm.sdk.platformtools.m2.j(rkVar.f108129r, "receive panelOpenSwitch " + i2Var, null);
        if (!i2Var.f443837a) {
            rkVar.A1();
        } else {
            rkVar.A1 = i2Var.f443838b;
            rk.H1(rkVar, null, null, null, 7, null);
        }
    }
}
