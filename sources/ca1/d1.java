package ca1;

import com.tencent.mm.plugin.appbrand.service.k4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import java.util.Map;
import nt0.g9;
import r53.a4;
import r53.i3;
import wq4.b4;

/* loaded from: classes7.dex */
public enum d1 implements a4 {
    INSTANCE;

    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        b4 b4Var;
        if (str == null || !str.equals("weapp_pushmsg")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAppBrandNotifyMsgHandler", "subType is err, return", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppBrandNotifyMsgHandler", "consumeNewXml subType:%s", str);
        String str2 = (String) map.get(".sysmsg.weapp_pushmsg.title");
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAppBrandNotifyMsgHandler", "title is null, return", null);
            return null;
        }
        if (x8.K0((String) map.get(".sysmsg.weapp_pushmsg.wxa_nickname"))) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAppBrandNotifyMsgHandler", "nickname is null, return", null);
            return null;
        }
        String str3 = (String) map.get(".sysmsg.weapp_pushmsg.busi_msgid");
        if (x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAppBrandNotifyMsgHandler", "msgId is null, return", null);
            return null;
        }
        if (p0Var == null || (b4Var = p0Var.f66635a) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAppBrandNotifyMsgHandler", "addMsgInfo or addMsgInfo.addMsg is null! should not happen", null);
            return null;
        }
        String str4 = (String) map.get(".sysmsg.weapp_pushmsg.weappinfo.appid");
        if (x8.K0(str4)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaAppBrandNotifyMsgHandler", "appId is null", null);
        }
        String str5 = (String) map.get(".sysmsg.weapp_pushmsg.weappinfo.pagepath");
        if (x8.K0(str5)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaAppBrandNotifyMsgHandler", "pagePath is null", null);
        }
        String strG = yy0.j1.g(b4Var.f395287h);
        String strG2 = yy0.j1.g(b4Var.f395284e);
        i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG2, b4Var.f395294r);
        boolean z16 = i8VarH2.getMsgId() > 0;
        i8VarH2.v1(b4Var.f395294r);
        i8VarH2.h1(g9.m(strG2, b4Var.f395291o));
        i8VarH2.setType(872415281);
        i8VarH2.g1(strG);
        i8VarH2.p1(0);
        i8VarH2.C1(3);
        i8VarH2.G1("appbrand_notify_message");
        i8VarH2.r3(b4Var.f395292p);
        if (g9.v("appbrand_notify_message") == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAppBrandNotifyMsgHandler", "empty appbrand notify message, insert tips message", null);
            i8 i8Var = new i8();
            i8Var.setType(872415281);
            i8Var.G1("appbrand_notify_message");
            i8Var.g1("");
            i8Var.h1(i8VarH2.getCreateTime() - 1);
            i8Var.p1(2);
            i8Var.C1(4);
            g9.x(i8Var);
        }
        g9.n(i8VarH2, p0Var);
        if (z16) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().Db(b4Var.f395294r, i8VarH2);
        } else {
            g9.x(i8VarH2);
        }
        p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p("appbrand_notify_message");
        if (p3VarP != null) {
            p3VarP.f2(134217728);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().a0(p3VarP, "appbrand_notify_message", true, true);
        }
        k4 k4Var = (k4) bv4.n0.c(k4.class);
        String str6 = k4Var != null ? ((com.tencent.mm.plugin.appbrand.app.x) k4Var).f70980d : null;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        if (str2 == null) {
            str2 = "";
        }
        g0Var.c(19724, 3, 0, 0, 0, 0, null, 0, 0, 0, str4, str5, null, str3, 0, null, str2.replaceAll("[_a-zA-Z0-9]", "*"), 0, null, null, str6);
        return null;
    }
}
