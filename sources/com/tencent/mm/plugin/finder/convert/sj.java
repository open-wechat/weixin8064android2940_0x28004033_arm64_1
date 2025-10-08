package com.tencent.mm.plugin.finder.convert;

import java.util.Map;

/* loaded from: classes2.dex */
public final class sj implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public static final sj f98840a = new sj();

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[1] = new oh5.l("finder_context_id", fx1.b.c());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[2] = new oh5.l("finder_tab_context_id", fx1.b.d());
        yc2.s1 s1Var = yc2.s1.f434493e;
        lVarArr[3] = new oh5.l("live_enter_status", 1L);
        lVarArr[4] = new oh5.l("share_username", "");
        return ph5.c1.j(lVarArr);
    }
}
