package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.Random;

/* loaded from: classes9.dex */
public abstract class h1 {
    public static void a(Map map, e1 e1Var) {
        int iQ;
        if (e1Var == null || map == null) {
            return;
        }
        String str = (String) map.get(".sysmsg.report_rule.$report_id");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        c1 c1Var = e1Var.C2;
        c1Var.f131816a = str;
        c1Var.f131817b = x8.O((String) map.get(".sysmsg.report_rule.report_mode"), 0);
        c1Var.f131818c = x8.O((String) map.get(".sysmsg.report_rule.report_sample"), 0);
        if (c1Var.f131819d == null) {
            int i16 = c1Var.f131817b;
            if (i16 == 0) {
                c1Var.f131819d = Boolean.TRUE;
            } else if (i16 == 1) {
                c1Var.f131819d = Boolean.FALSE;
            } else if (i16 == 2) {
                e1 e1VarS0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(e1Var.field_msgId);
                if (e1VarS0 != null) {
                    c1Var.f131819d = Boolean.valueOf(e1VarS0.field_needReport);
                } else {
                    try {
                        rg0.j1.i();
                        iQ = new Random(rg0.j1.b().h() ^ System.nanoTime()).nextInt(10001);
                    } catch (Exception unused) {
                        iQ = x8.Q(10000, 0);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageParser", "randomValue:%d, reportSample:%d", Integer.valueOf(iQ), Integer.valueOf(c1Var.f131818c));
                    if (iQ < c1Var.f131818c) {
                        c1Var.f131819d = Boolean.TRUE;
                    } else {
                        c1Var.f131819d = Boolean.FALSE;
                    }
                }
            }
            if (c1Var.f131819d == null) {
                c1Var.f131819d = Boolean.FALSE;
            }
        }
        boolean zM1 = x8.m1(c1Var.f131819d, false);
        e1Var.field_needReport = zM1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageParser", "gameMessageId:%s, needReport:%b", e1Var.field_gameMsgId, Boolean.valueOf(zM1));
    }

    public static void b(Map map, e1 e1Var) {
        h0 h0Var = e1Var.f131850i2;
        String str = (String) map.get(".sysmsg.gamecenter.floatlayer.open_url");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        h0Var.f131888a = str;
        boolean z17 = x8.O((String) map.get(".sysmsg.gamecenter.floatlayer.full_screen"), 0) == 1;
        h0 h0Var2 = e1Var.f131850i2;
        h0Var2.f131889b = z17;
        h0Var2.f131890c = x8.O((String) map.get(".sysmsg.gamecenter.floatlayer.orientation"), 0);
        h0Var2.f131891d = x8.O((String) map.get(".sysmsg.gamecenter.floatlayer.is_transparent"), 0) == 1;
    }
}
