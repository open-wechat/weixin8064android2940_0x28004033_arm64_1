package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;

/* loaded from: classes7.dex */
public final class w3 {
    public w3(kotlin.jvm.internal.i iVar) {
    }

    public static final boolean a(w3 w3Var, rn0.q qVar, nx4.c cVar) {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z16;
        boolean z17;
        w3Var.getClass();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(1293L, 34L, 1L);
        com.tencent.mm.pluginsdk.ui.tools.h0 h0Var = (com.tencent.mm.pluginsdk.ui.tools.h0) qVar.x(com.tencent.mm.pluginsdk.ui.tools.h0.class);
        if (h0Var != null) {
            String appId = h0Var.f181205b;
            kotlin.jvm.internal.o.f(appId, "appId");
            String str5 = h0Var.f181206c;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = h0Var.f181207d;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = h0Var.f181209f;
            String str8 = str7 != null ? str7 : "";
            boolean z18 = h0Var.f181210g;
            z16 = h0Var.f181214k;
            str4 = str8;
            str = appId;
            str2 = str5;
            str3 = str6;
            z17 = z18;
        } else {
            str = "";
            str2 = str;
            str3 = str2;
            str4 = str3;
            z16 = false;
            z17 = false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (!(!(com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347439j) ^ true) || ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Mc(str))) {
            g0Var.B(1293L, 84L, 1L);
            return false;
        }
        g0Var.B(1293L, 83L, 1L);
        i40.d0 d0Var = new i40.d0();
        d0Var.f266620a = str;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            d0Var.f266621b = str2;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            d0Var.f266622c = str3;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            d0Var.f266625f = str4;
        }
        d0Var.f266623d = Boolean.valueOf(z17);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = cVar.B() ? LiteAppOpenScene.GROUPCHAT : LiteAppOpenScene.SINGLECHAT;
        if (z16 && oy4.l.f323156b.a(RepairerConfigMvvmItem_AskShare.class, false)) {
            lf0.g gVar = new lf0.g();
            gVar.o("shareImageCardFlag", 1);
            liteAppReferrerInfo.extraData = gVar;
        }
        d0Var.f266644y = liteAppReferrerInfo;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(cVar.g(), d0Var, new u3(tw4.e1.P(cVar.g(), cVar.g().getString(R.string.f46545yv), cVar.g().getString(R.string.f46576zq), true, true, v3.f192842d), cVar));
        return true;
    }

    public final ju0.d b(com.tencent.mm.storage.i8 i8Var, nx4.c ui6) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        ju0.d dVar = new ju0.d();
        if (i8Var == null) {
            return dVar;
        }
        qn4.c cVar = new qn4.c();
        String strX1 = i8Var.X1();
        if (strX1 == null) {
            strX1 = "";
        }
        cVar.fromXml(strX1);
        bn4.b bVarM = cVar.m();
        fn4.c cVar2 = bVarM != null ? (fn4.c) bVarM.getCustom(bVarM.f17155e + 62) : null;
        if (cVar2 == null) {
            return dVar;
        }
        String strP = cVar2.p();
        dVar.f284166o = strP != null ? strP : "";
        dVar.b();
        String strT = cVar2.t();
        if (strT != null) {
            if (strT.length() > 0) {
                dVar.f284160f = strT;
            }
        }
        String str = dVar.f284159e;
        dVar.f284158d = kotlin.jvm.internal.o.b(str, "photo") ? ju0.c.f284154d : kotlin.jvm.internal.o.b(str, "video") ? ju0.c.f284155e : ju0.c.f284156f;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nya));
        if (dVar.f284164m.length() > 0) {
            sb6.append(" \u00b7 ");
            sb6.append(dVar.f284164m);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        dVar.f284163i = string;
        Activity activityG = ui6.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        dVar.f284173v = com.tencent.mm.modelimage.c2.ya().e0(i8Var, i8Var.I0(), is4.a.g(activityG), false);
        return dVar;
    }
}
