package com.tencent.mm.plugin.brandservice.ui.timeline;

import nt0.aa;

/* loaded from: classes6.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f88714d = new g0();

    public g0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.c1 c1VarA;
        rj1.f0 f0Var = (rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class));
        f0Var.getClass();
        f0Var.j().C(String.valueOf("Biz_" + rg0.j1.b().j() + "_UserHasMigrateUnEncryptBizDb"), false);
        lt4.i0 i0Var = gl.j1.M;
        i0Var.getClass();
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.f300486a;
        kotlin.jvm.internal.o.g(table, "table");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(aa.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(aa.class);
        }
        ht4.i0 i0VarL2 = ((aa) c1VarA).L2();
        if (i0VarL2 != null) {
            i0VarL2.delete(table, null, null);
        }
        return oh5.f0.f319900a;
    }
}
