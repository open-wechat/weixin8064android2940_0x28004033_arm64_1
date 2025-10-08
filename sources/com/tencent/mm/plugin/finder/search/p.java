package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Map;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class p implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f118365a;

    public p(kotlin.jvm.internal.h0 h0Var) {
        this.f118365a = h0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        long j16;
        oh5.l[] lVarArr = new oh5.l[5];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        oh5.l lVar = new oh5.l("behaviour_session_id", strYa);
        boolean z16 = false;
        lVarArr[0] = lVar;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[1] = new oh5.l("finder_context_id", fx1.b.c());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[2] = new oh5.l("finder_tab_context_id", fx1.b.d());
        FinderContact finderContact = (FinderContact) ((wl2) this.f118365a.f292782d).getCustom(0);
        if (finderContact != null && finderContact.getLiveStatus() == 1) {
            z16 = true;
        }
        if (z16) {
            yc2.s1 s1Var = yc2.s1.f434493e;
            j16 = 1;
        } else {
            yc2.s1 s1Var2 = yc2.s1.f434493e;
            j16 = 2;
        }
        lVarArr[3] = new oh5.l("live_enter_status", Long.valueOf(j16));
        lVarArr[4] = new oh5.l("share_username", "");
        return ph5.c1.j(lVarArr);
    }
}
