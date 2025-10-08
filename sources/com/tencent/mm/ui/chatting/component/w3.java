package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.os.Bundle;
import android.view.ViewStub;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes7.dex */
public abstract class w3 {
    public static void a(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, Intent intent) {
        if (cVar == null || i8Var == null || intent == null) {
            return;
        }
        String strV = cVar.v();
        String strH1 = cVar.s().h1();
        boolean z16 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187075r;
        if (cVar.A() || z16) {
            if (cVar.A()) {
                String strS = nt0.g9.s(i8Var.j());
                if (strH1 != null && strS != null && strS.length() > 0) {
                    strH1 = strS;
                }
            } else {
                strH1 = i8Var.D0();
            }
        }
        Bundle bundle = new Bundle();
        if (cVar.A()) {
            bundle.putInt("stat_scene", 2);
        } else {
            bundle.putInt("stat_scene", nt0.b2.E(strV) ? 7 : 1);
        }
        bundle.putString("stat_msg_id", "msg_" + Long.toString(i8Var.P0()));
        bundle.putString("stat_chat_talker_username", strV);
        bundle.putString("stat_send_msg_user", strH1);
        intent.putExtra("_stat_obj", bundle);
    }

    public static boolean b(com.tencent.mm.storage.i8 i8Var, String str) {
        long jA = nt0.kc.a();
        long createTime = i8Var.getCreateTime();
        if (jA - createTime <= c(i8Var)) {
            return false;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && com.tencent.mm.vfs.w6.k(str)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingLogic", "cur time: %s, msg time: %s, path: %s.", Long.valueOf(jA), Long.valueOf(createTime), str);
        return true;
    }

    public static long c(com.tencent.mm.storage.i8 i8Var) {
        int iB;
        rn0.q qVarU;
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChattingLogic", "getImgVideoExpireIntervalTime, msg is null.", null);
            iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MsgCommonMediaExpiredInterval", 1209600);
        } else if (i8Var.L2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingLogic", "getImgVideoExpireIntervalTime, isImage", null);
            iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MsgCommonImgExpiredInterval", 1209600);
        } else if (i8Var.isVideo() || i8Var.X2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingLogic", "getImgVideoExpireIntervalTime, isVideo", null);
            iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MsgCommonVideoExpiredInterval", 1209600);
        } else {
            if (i8Var.n2() && (qVarU = rn0.q.u(i8Var.j())) != null && qVarU.f347435i == 6) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingLogic", "getImgVideoExpireIntervalTime, isFileMsg", null);
                iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MsgFileExpiredInterval", 1209600);
            } else {
                Integer numValueOf = Integer.valueOf(i8Var.getType());
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChattingLogic", "getImgVideoExpireIntervalTime, is nothing type = %s, stack = %s.", numValueOf, new com.tencent.mm.sdk.platformtools.c4());
                iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("MsgCommonMediaExpiredInterval", 1209600);
            }
        }
        return iB * 1000;
    }

    public static ViewStub d(MMFragment mMFragment, int i16) {
        ViewStub viewStub = (ViewStub) mMFragment.findViewById(i16);
        if (viewStub != null) {
            viewStub.inflate();
        }
        return viewStub;
    }

    public static boolean e(String str) {
        int type;
        if (!nt0.b2.H(str)) {
            if ((com.tencent.mm.storage.d3.B4(str) || com.tencent.mm.storage.d3.d4(str)) && !nt0.w1.K(str)) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
                if (d3VarN != null) {
                    int type2 = d3VarN.getType();
                    com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(d3VarN.Q0(), true);
                    type = d3VarN2 != null ? d3VarN2.getType() : -1;
                    i = type2;
                } else {
                    type = -1;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingLogic", "isStranger:%s type:%d etype:%d", str, Integer.valueOf(i), Integer.valueOf(type));
                return true;
            }
        }
        return false;
    }
}
