package com.tencent.mm.ui.chatting.viewitems;

import android.text.TextUtils;
import android.widget.TextView;

/* loaded from: classes7.dex */
public abstract class on {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f192004a;

    public static void a(a2 a2Var, rn0.q qVar, int i16) {
        String str = qVar.f347423f;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        String strTrim = str.trim();
        if (TextUtils.isEmpty(strTrim)) {
            a2Var.H.setText("");
            a2Var.H.setVisibility(8);
            return;
        }
        a2Var.H.setText(strTrim);
        a2Var.H.setVisibility(0);
        TextView textView = a2Var.H;
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        textView.post(new nn(textView, strTrim));
    }

    public static boolean b(rn0.q qVar, h21.b5 b5Var, int i16) {
        boolean zA;
        if (b5Var == null) {
            rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
            zA = aVar != null ? ud.r.a(aVar.f347179s, i16) : false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[wantShowFinancialLicenseFlag] attrs is null, get showFinancialLicenseFlag flag from AppContentAppBrandPiece showFinancialLicenseFlag:%b", Boolean.valueOf(zA));
        } else {
            rn0.a aVar2 = (rn0.a) qVar.x(rn0.a.class);
            if (b5Var.F0() == null || qVar.f347498x2 <= b5Var.F0().f73023d || aVar2 == null) {
                zA = ud.r.a(b5Var.D0() != null ? b5Var.D0().f258306s : 0, i16);
            } else {
                boolean zA2 = ud.r.a(aVar2.f347179s, i16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[wantShowFinancialLicenseFlag] appbrandVersion:%d, appVersion:%d", Integer.valueOf(qVar.f347498x2), Integer.valueOf(b5Var.F0().f73023d));
                zA = zA2;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[wantShowFinancialLicenseFlag] use attrs:%b", Boolean.valueOf(zA));
        }
        return zA;
    }

    public static boolean c(int i16, int i17, h21.b5 b5Var, int i18) {
        boolean zC;
        if (b5Var == null) {
            zC = ud.r.c(i17, i18);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[wantShowRelievedBuyFlag] attrs is null, get showRelievedBuy flag from AppContentAppBrandPiece showRelievedBuy:%b", Boolean.valueOf(zC));
        } else {
            if (b5Var.F0() == null || i16 <= b5Var.F0().f73023d) {
                zC = ud.r.c(b5Var.D0() != null ? b5Var.D0().f258304q : 0, i18);
            } else {
                boolean zC2 = ud.r.c(i17, i18);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[wantShowRelievedBuyFlag] appbrandVersion:%d, appVersion:%d", Integer.valueOf(i16), Integer.valueOf(b5Var.F0().f73023d));
                zC = zC2;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[wantShowRelievedBuyFlag] use attrs:%b", Boolean.valueOf(zC));
        }
        return zC & (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.relievedbuy, 0) == 1);
    }

    public static boolean d(rn0.q qVar, h21.b5 b5Var, int i16) {
        boolean zB;
        if (b5Var == null) {
            rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
            zB = aVar != null ? ud.r.b(aVar.f347178r, i16) : false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[isShowFlagshipTag] attrs is null, get showFlagshipFlag from AppContentAppBrandPiece showFlagshipFlag:%b", Boolean.valueOf(zB));
        } else {
            rn0.a aVar2 = (rn0.a) qVar.x(rn0.a.class);
            if (b5Var.F0() == null || qVar.f347498x2 <= b5Var.F0().f73023d || aVar2 == null) {
                zB = ud.r.b(b5Var.D0() != null ? b5Var.D0().f258305r : 0, i16);
            } else {
                boolean zB2 = ud.r.b(aVar2.f347178r, i16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[isShowFlagshipTag] appbrandVersion:%d, appVersion:%d", Integer.valueOf(qVar.f347498x2), Integer.valueOf(b5Var.F0().f73023d));
                zB = zB2;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemForAppBrandUtils", "[isShowFlagshipTag] use attrs:%b", Boolean.valueOf(zB));
        }
        if (zB) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_flagship_store, 0) == 1;
        }
        return false;
    }

    public static boolean e(rn0.q qVar, h21.b5 b5Var, int i16) {
        return b(qVar, b5Var, 2) || b(qVar, b5Var, i16);
    }

    public static boolean f(rn0.q qVar, h21.b5 b5Var, int i16) {
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        boolean z16 = aVar != null && aVar.f347177q;
        int i17 = qVar.f347498x2;
        int i18 = aVar != null ? aVar.f347176p : 0;
        boolean zC = c(i17, i18, b5Var, 2);
        boolean zC2 = c(i17, i18, b5Var, i16);
        boolean z17 = i16 == 16;
        if (zC) {
            return true;
        }
        return zC2 && (!z17 || z16);
    }
}
