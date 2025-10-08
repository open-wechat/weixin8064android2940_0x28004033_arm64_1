package cc2;

import pp2.qa;
import qb2.dd;

/* loaded from: classes.dex */
public abstract class c9 {
    public static final void a(p8 p8Var) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "exposeImpl", null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.T1, ph5.c1.k(new oh5.l("liveid", String.valueOf(((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0))), new oh5.l("feedid", ah0.v.t(((zd2.x0) p8Var.c(zd2.x0.class)).f444313m)), new oh5.l("panel_sence", "3")), null, null, null, null, false, 124, null);
        dd ddVarF = p8Var.f();
        if (ddVarF != null) {
            ((qb2.e4) ddVarF).G(p8Var.f22521d, ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0), ((zd2.v0) p8Var.c(zd2.v0.class)).f444185n, null, 62);
        }
    }
}
