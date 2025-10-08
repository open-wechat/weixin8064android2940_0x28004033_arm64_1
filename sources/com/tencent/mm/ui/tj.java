package com.tencent.mm.ui;

import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import wq4.fa6;
import wq4.kr2;

/* loaded from: classes9.dex */
public abstract class tj {
    public static boolean a(com.tencent.mm.sdk.platformtools.r4 r4Var, int i16, String str) {
        if (str.equals("EnableFinderUnreadCountToTab")) {
            ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
            if (oc0.f120146a.m() == -100) {
                return true;
            }
        }
        String strConcat = "active".concat(str);
        boolean z16 = r4Var.getBoolean(strConcat, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnreadCountHelper", "countToTab unreadCount %d dynaCfgKey %s activeDisable %b ", Integer.valueOf(i16), str, Boolean.valueOf(z16));
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b(str, 0);
        if (i16 == 0) {
            if (!z16) {
                r4Var.putBoolean(strConcat, true);
            }
            return iB == 1;
        }
        if (iB != 1) {
            return !z16;
        }
        if (z16) {
            r4Var.putBoolean(strConcat, false);
        }
        return true;
    }

    public static int b() {
        int iS0;
        int i16;
        int i17;
        int i18;
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UnreadCountHelper", "getFindTabUnreadCount, but mmcore not ready", null);
            return 0;
        }
        int iA = ((nt0.w1.o() & 64) == 0 && (nt0.w1.q() & 32768) == 0) ? nt0.c1.a() + 0 : 0;
        if ((nt0.w1.o() & 256) == 0) {
            com.tencent.mm.storage.n9 n9VarGa = yv0.w.ga();
            iS0 = (n9VarGa != null ? n9VarGa.S0() + 0 : 0) + qo4.s1.a().getShakeMessageUnreadCnt();
        } else {
            iS0 = 0;
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("CountToTabConfig");
        if (a(r4VarM, iS0, "EnableShakeUnreadCountToTab")) {
            iA += iS0;
        }
        if ((nt0.w1.o() & 32768) == 0 && cw3.q0.a() != null) {
            com.tencent.mm.plugin.sns.storage.r1 r1Var = (com.tencent.mm.plugin.sns.storage.r1) cw3.q0.a();
            r1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("isHoldUnread", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            boolean z17 = r1Var.f156382e;
            SnsMethodCalculate.markEndTimeMs("isHoldUnread", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
            iA = z17 ? 0 : iA + ((com.tencent.mm.plugin.sns.storage.r1) cw3.q0.a()).S0();
        }
        g94.p pVarAa = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa();
        if (cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnreadCountHelper", "checkLookVisibility EuropeanUnionCountry", null);
        } else if (pVarAa.D()) {
            int iS = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().s();
            if (a(r4VarM, iS, "EnableStoriesUnreadCountToTab")) {
                LinkedList linkedList = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().f236891d;
                if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedList) && ((fa6) linkedList.getLast()).f398935p == 1) {
                    z16 = true;
                }
                if (z16 && iS > 0) {
                    iA += iS;
                }
            }
        }
        if (!((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).ma()) {
            return iA;
        }
        kr2 kr2VarG0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("Discovery");
        if (kr2VarG0 == null || (i18 = kr2VarG0.f403373e) <= 0) {
            kr2 kr2VarG02 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("FinderMentionEntrance");
            i16 = (kr2VarG02 == null || (i17 = kr2VarG02.f403373e) <= 0 || iA <= 0) ? iA : iA + i17;
        } else {
            i16 = i18 + iA;
        }
        return a(r4VarM, i16, "EnableFinderUnreadCountToTab") ? i16 : iA;
    }
}
