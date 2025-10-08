package com.tencent.mm.plugin.messenger.foundation;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e9;
import com.tencent.mm.storage.r2;
import nt0.l8;
import nt0.na;
import nt0.wb;
import r53.g4;
import r53.i3;
import r53.j4;
import r53.l4;
import wq4.b20;
import wq4.ee4;
import wq4.ml4;

/* loaded from: classes7.dex */
public class n2 implements g4 {
    @Override // r53.g4
    public void a(Object obj, b20 b20Var, int i16, byte[] bArr, boolean z16, ml4 ml4Var, j4 j4Var) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        if (b20Var.f395256d != 1) {
            return;
        }
        ee4 ee4Var = (ee4) new ee4().parseFrom(bArr);
        int i17 = ee4Var.f398123d;
        rg0.j1.u().d().l(2, null);
        r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UserInfoSyncExtension", "processModUserInfo bitFlag:%d status:%d PluginFlag:%d PluginSwitch:%d", Integer.valueOf(ee4Var.f398123d), Integer.valueOf(ee4Var.f398129m), Integer.valueOf(ee4Var.f398138v), Integer.valueOf(ee4Var.E));
        String selfUsername = yy0.j1.g(ee4Var.f398124e);
        String strG = yy0.j1.g(ee4Var.f398125f);
        String strG2 = yy0.j1.g(ee4Var.f398127h);
        String strG3 = yy0.j1.g(ee4Var.f398128i);
        int i18 = ee4Var.f398126g;
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(selfUsername, true);
        if (d3VarN == null || d3VarN.h1() == null || !d3VarN.h1().equals(selfUsername)) {
            d3VarN = new d3(selfUsername);
        }
        d3VarN.u1(ee4Var.G);
        d3VarN.U1(strG);
        d3VarN.d3(e9.q(ee4Var.S, ee4Var.f398133q, ee4Var.f398134r));
        d3VarN.g3(ee4Var.f398132p);
        d3VarN.h3(ee4Var.f398135s);
        d3VarN.f2(ee4Var.I);
        d3VarN.p3(ee4Var.D);
        d3VarN.g2(ee4Var.H);
        d3VarN.m3(i18);
        ((u1) ((i3) rg0.j1.s(i3.class))).fa().l0(d3VarN);
        r2VarD.w(2, selfUsername);
        kotlin.jvm.internal.o.g(selfUsername, "selfUsername");
        mh0.g.f304931a.h("USERINFO_USERNAME", selfUsername);
        r2VarD.w(4, strG);
        r2VarD.w(5, strG2);
        d3 d3VarH = nt0.w1.h();
        wb wbVar = wb.f314525c;
        String strD = wbVar.d(d3VarH.h1(), "login_user_name");
        String strU = rg0.j1.u().d().u(6, "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UserInfoSyncExtension", "checkSwitchInfoWhenMobileChange: wxid=%s, switchLastUsername=%s oldMobile=%s newMobile=%s", d3VarH.h1(), strD, strU, strG3);
        if (b(strU, strD)) {
            wbVar.i(d3VarH.h1(), "login_user_name", x8.u1(strG3, x8.u1(d3VarH.y0(), d3VarH.h1())));
        }
        l8 l8Var = l8.f314322c;
        String strA = l8Var.a("login_user_name", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UserInfoSyncExtension", "checkSwitchInfoWhenMobileChange: wxid=%s, loginUsername=%s oldMobile=%s newMobile=%s", d3VarH.h1(), strA, strU, strG3);
        if (b(strU, strA)) {
            l8Var.d("login_user_name", x8.u1(strG3, x8.u1(d3VarH.y0(), d3VarH.h1())));
        }
        r2VarD.w(6, strG3);
        r2VarD.w(9, Integer.valueOf(i18));
        int i19 = ee4Var.f398129m;
        String str15 = "code=" + Integer.toHexString(i19) + ", status = " + i19;
        if ((i19 & 1) != 0) {
            str15 = str15 + ", open";
        }
        if ((i19 & 2) != 0) {
            str15 = str15 + ", email-verified";
        }
        if ((i19 & 4) != 0) {
            str15 = str15 + ", mobile-verified";
        }
        if ((i19 & 8) != 0) {
            str15 = str15 + ", hide-qq-search";
        }
        if ((i19 & 16) != 0) {
            str15 = str15 + ", hide-qq-promote";
        }
        if ((i19 & 32) != 0) {
            str15 = str15 + ", need-verify";
        }
        if ((i19 & 64) != 0) {
            str15 = str15 + ", has-qq-msg";
        }
        if ((i19 & 128) != 0) {
            str15 = str15 + ", no-qq-promote";
        }
        if ((i19 & 256) != 0) {
            str15 = str15 + ", no-mobile-promote";
        }
        if ((i19 & 512) != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str15);
            sb6.append(", hide-mobile_search");
        }
        r2VarD.w(7, Integer.valueOf(ee4Var.f398129m));
        na naVar = new na();
        na naVarA = na.a();
        naVar.f314348a = 1;
        int i26 = ee4Var.f398132p;
        naVar.f314349b = i26;
        naVar.f314352e = ee4Var.f398135s;
        naVar.f314354g = ee4Var.S;
        naVar.f314356i = ee4Var.f398133q;
        naVar.f314355h = ee4Var.f398134r;
        naVar.f314353f = ee4Var.D;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UserInfoSyncExtension", "[modPersonalCard] mod Sex: %s, Signature: %s, Country: %s, Province: %s, City: %s, Weibo: %s,", Integer.valueOf(i26), ee4Var.f398135s, ee4Var.S, ee4Var.f398133q, ee4Var.f398134r, ee4Var.D);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UserInfoSyncExtension", "[modPersonalCard] origin Sex: %s, Signature: %s, Country: %s, Province: %s, City: %s, Weibo: %s,", Integer.valueOf(naVarA.f314349b), naVarA.f314352e, naVarA.f314354g, naVarA.f314356i, naVarA.f314355h, naVarA.f314353f);
        na.e(naVar);
        StringBuilder sb7 = new StringBuilder("userinfo Plugstate: ");
        int i27 = ee4Var.f398138v;
        String str16 = "code=" + Integer.toHexString(i27) + ", pluginFlag = " + i27;
        if ((i27 & 1) != 0) {
            str = str16 + ", QQMAIL_UNINSTALL";
        } else {
            str = str16 + ", QQMAIL_INSTALL";
        }
        if ((i27 & 2) != 0) {
            str2 = str + ", PM_UNINSTALL";
        } else {
            str2 = str + ", PM_INSTALL";
        }
        if ((i27 & 4) != 0) {
            str3 = str2 + ", FM_UNINSTALL";
        } else {
            str3 = str2 + ", FM_INSTALL";
        }
        if ((i27 & 8) != 0) {
            str4 = str3 + ", WEIBO_UNINSTALL";
        } else {
            str4 = str3 + ", WEIBO_INSTALL";
        }
        if ((i27 & 16) != 0) {
            str5 = str4 + ", MEDIANOTE_UNINSTALL";
        } else {
            str5 = str4 + ", MEDIANOTE_INSTALL";
        }
        if ((i27 & 32) != 0) {
            str6 = str5 + ", QMSG_UNINSTALL";
        } else {
            str6 = str5 + ", QMSG_INSTALL";
        }
        if ((i27 & 64) != 0) {
            str7 = str6 + ", BOTTLE_UNINSTALL";
        } else {
            str7 = str6 + ", BOTTLE_INSTALL";
        }
        if ((i27 & 128) != 0) {
            str8 = str7 + ", QSYNC_UNISTALL";
        } else {
            str8 = str7 + ", QSYNC_INSTALL";
        }
        if ((i27 & 256) != 0) {
            str9 = str8 + ", SHAKE_UNISTALL";
        } else {
            str9 = str8 + ", SHAKE_INSTALL";
        }
        if ((i27 & 512) != 0) {
            str10 = str9 + ", LBS_UNISTALL";
        } else {
            str10 = str9 + ", LBS_INSTALL";
        }
        if ((i27 & 1024) != 0) {
            str11 = str10 + ", BOTTLE_CHART_INSTALL";
        } else {
            str11 = str10 + ", BOTTLE_CHART_INSTALL";
        }
        if ((i27 & 4096) != 0) {
            str12 = str11 + ",CHECKQQF_UNINSTALL";
        } else {
            str12 = str11 + ",CHECKQQF_INSTALL";
        }
        if ((i27 & 32768) != 0) {
            str13 = str12 + ",MM_FEEDSAPP_UNINSTALL";
        } else {
            str13 = str12 + ",MM_FEEDSAPP_INSTALL";
        }
        sb7.append(str13);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UserInfoSyncExtension", sb7.toString(), null);
        r2VarD.w(34, Integer.valueOf(ee4Var.f398138v));
        r2VarD.w(8200, Boolean.valueOf(x8.m1(Boolean.valueOf(1 == ee4Var.f398137u.f403013d), false)));
        r2VarD.w(8201, Integer.valueOf(x8.j1(Integer.valueOf(ee4Var.f398137u.f403014e.f403925d), 22)));
        r2VarD.w(8208, Integer.valueOf(x8.j1(Integer.valueOf(ee4Var.f398137u.f403014e.f403926e), 8)));
        r2VarD.w(66049, Integer.valueOf(ee4Var.f398139w));
        r2VarD.w(66050, ee4Var.f398140x);
        r2VarD.w(40, Integer.valueOf(ee4Var.E));
        l8Var.d("last_login_use_voice", ee4Var.E + "");
        r2VarD.w(41, Integer.valueOf(ee4Var.I));
        r2VarD.w(43, ee4Var.H);
        r2VarD.w(868518889, Integer.valueOf(ee4Var.Q));
        r2VarD.w(42, ee4Var.G);
        r2VarD.w(65825, "" + ee4Var.K);
        r2VarD.w(65826, "" + ee4Var.L);
        String str17 = (String) rg0.j1.u().d().l(65830, null);
        if ((str17 != null ? str17 : "").length() == 0 && (str14 = ee4Var.R) != null && str14.length() > 0) {
            rg0.j1.u().d().w(65830, str14);
        }
        l4.b(1, ee4Var);
    }

    public final boolean b(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            return false;
        }
        return (str.startsWith("+") || str2.startsWith("+")) ? str.endsWith(str2) || str2.endsWith(str) : str.equals(str2);
    }
}
