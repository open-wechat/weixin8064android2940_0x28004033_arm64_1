package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class pj implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107855d;

    public pj(rk rkVar) {
        this.f107855d = rkVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        rk rkVar = this.f107855d;
        if (!zBooleanValue) {
            rkVar.f108136u1 = true;
            return;
        }
        rkVar.f108136u1 = false;
        qb2.dd ddVarJ = qb2.nc.f334681a.j(rkVar.R0());
        if (ddVarJ != null) {
            ((qb2.e4) ddVarJ).z(((zd2.x0) rkVar.P0(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) rkVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) rkVar.P0(zd2.x0.class)).f444321u, 1, new oj(rkVar));
        }
    }
}
