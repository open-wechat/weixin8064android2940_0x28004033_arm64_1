package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct;

/* loaded from: classes9.dex */
public final class z3 {

    /* renamed from: a */
    public static final z3 f97244a = new z3();

    public final void a(String commentScene, String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        FinderBroadcastEidExposeStruct finderBroadcastEidExposeStruct = new FinderBroadcastEidExposeStruct();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        finderBroadcastEidExposeStruct.f53693d = System.currentTimeMillis();
        finderBroadcastEidExposeStruct.u("");
        finderBroadcastEidExposeStruct.p(str != null ? wk5.i0.r(str, ",", ";", false) : "");
        finderBroadcastEidExposeStruct.A("");
        finderBroadcastEidExposeStruct.y("");
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidExposeStruct.w(strYa);
        if (str2 == null) {
            str2 = "";
        }
        finderBroadcastEidExposeStruct.r(str2);
        finderBroadcastEidExposeStruct.q(commentScene);
        finderBroadcastEidExposeStruct.x("");
        finderBroadcastEidExposeStruct.v("");
        finderBroadcastEidExposeStruct.f53704o = finderBroadcastEidExposeStruct.b("ref_commentscene", "", true);
        if (str3 == null) {
            str3 = "";
        }
        finderBroadcastEidExposeStruct.s(str3);
        finderBroadcastEidExposeStruct.t(str4 != null ? wk5.i0.r(str4, ",", ";", false) : "");
        finderBroadcastEidExposeStruct.z(((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
        finderBroadcastEidExposeStruct.k();
    }

    public final void b(String commentScene, String str, String str2, String str3) {
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
        finderBroadcastEidClickStruct.u("");
        finderBroadcastEidClickStruct.p("");
        finderBroadcastEidClickStruct.B("");
        finderBroadcastEidClickStruct.y("");
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidClickStruct.w(strYa);
        if (str == null) {
            str = "";
        }
        finderBroadcastEidClickStruct.r(str);
        finderBroadcastEidClickStruct.q(commentScene);
        finderBroadcastEidClickStruct.A("");
        finderBroadcastEidClickStruct.x("");
        finderBroadcastEidClickStruct.v("");
        if (str2 == null) {
            str2 = "";
        }
        finderBroadcastEidClickStruct.s(str2);
        finderBroadcastEidClickStruct.t(str3 != null ? wk5.i0.r(str3, ",", ";", false) : "");
        finderBroadcastEidClickStruct.z(((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Md());
        finderBroadcastEidClickStruct.k();
    }

    public final void c(String hashCode, String commentScene, String pagId, String pgUdfKv) {
        kotlin.jvm.internal.o.g(hashCode, "hashCode");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(pagId, "pagId");
        kotlin.jvm.internal.o.g(pgUdfKv, "pgUdfKv");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareReportUtil", "reportPageEnter commentScene: " + commentScene + " pagId: " + pagId + " pgUdfKv: " + pgUdfKv, null);
        FinderBroadcastPageInStruct finderBroadcastPageInStruct = new FinderBroadcastPageInStruct();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        finderBroadcastPageInStruct.q(strC);
        finderBroadcastPageInStruct.r(pagId);
        finderBroadcastPageInStruct.p(commentScene);
        finderBroadcastPageInStruct.s(wk5.i0.r(pgUdfKv, ",", ";", false));
        yc2.z0.f434729a.b(new yc2.y0(hashCode, finderBroadcastPageInStruct));
    }
}
