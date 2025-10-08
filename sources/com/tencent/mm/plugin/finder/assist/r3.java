package com.tencent.mm.plugin.finder.assist;

import java.util.Map;
import pp2.qa;
import qb2.nc;
import wq4.jp1;

/* loaded from: classes.dex */
public final class r3 {

    /* renamed from: a, reason: collision with root package name */
    public static final r3 f97037a = new r3();

    public final void a(yc2.q1 clickId, Integer num) {
        String str;
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(clickId, "clickId");
        oh5.l[] lVarArr = new oh5.l[3];
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var == null || (str = v0Var.f444185n) == null) {
            str = "";
        }
        lVarArr[0] = new oh5.l("finder_username", str);
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        lVarArr[1] = new oh5.l("liveid", ((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? "" : Long.valueOf(jp1Var.getLong(0))).toString());
        zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
        lVarArr[2] = new oh5.l("feedid", x0Var2 != null ? ah0.v.t(x0Var2.f444313m) : "");
        Map mapK = ph5.c1.k(lVarArr);
        if (num != null) {
            mapK.put("switch_states", String.valueOf(num.intValue()));
        }
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.m1 m1Var = yc2.m1.f434097d;
        qa.j5(qaVar, clickId, mapK, null, "temp_30", null, null, false, 52, null);
    }

    public final void b(yc2.r1 ExposeId) {
        String str;
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(ExposeId, "ExposeId");
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        oh5.l[] lVarArr = new oh5.l[3];
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var == null || (str = v0Var.f444185n) == null) {
            str = "";
        }
        lVarArr[0] = new oh5.l("finder_username", str);
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        lVarArr[1] = new oh5.l("liveid", ((x0Var == null || (jp1Var = x0Var.f444317q) == null) ? "" : Long.valueOf(jp1Var.getLong(0))).toString());
        zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
        lVarArr[2] = new oh5.l("feedid", x0Var2 != null ? ah0.v.t(x0Var2.f444313m) : "");
        Map mapK = ph5.c1.k(lVarArr);
        yc2.m1 m1Var = yc2.m1.f434097d;
        qa.w4(qaVar, ExposeId, mapK, null, "temp_30", null, null, false, 52, null);
    }
}
