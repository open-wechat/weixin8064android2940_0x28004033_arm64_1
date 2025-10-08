package com.tencent.mm.ui.chatting;

import com.tencent.mm.pointers.PString;
import wq4.u26;

/* loaded from: classes4.dex */
public abstract class e {
    public static void a(a aVar, com.tencent.mm.storage.i8 i8Var, String str, String str2) {
        String strV0 = i8Var.V0();
        boolean zE4 = com.tencent.mm.storage.d3.E4(strV0);
        String strS = i8Var.J0() == 1 ? nt0.w1.s() : zE4 ? nt0.g9.s(i8Var.j()) : strV0;
        tv0.x xVar = new tv0.x();
        xVar.a("20source_publishid", str + ",");
        xVar.a("21uxinfo", str2 + ",");
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(",");
        xVar.a("22clienttime", sb6.toString());
        xVar.a("23video_statu", ",");
        StringBuilder sb7 = new StringBuilder();
        sb7.append(i8Var.getType() != 62 ? 2 : 1);
        sb7.append(",");
        xVar.a("24source_type", sb7.toString());
        StringBuilder sb8 = new StringBuilder();
        sb8.append(zE4 ? 4 : 3);
        sb8.append(",");
        xVar.a("25scene", sb8.toString());
        xVar.a("26action_type", aVar.f186719d + ",");
        xVar.a("27scene_chatname", strV0 + ",");
        xVar.a("28scene_username", strS + ",");
        xVar.a("29curr_publishid", ",");
        xVar.a("30curr_msgid", i8Var.P0() + ",");
        xVar.a("31curr_favid", "0,");
        xVar.a("32elapsed_time", "0,");
        xVar.a("33load_time", "0,");
        xVar.a("34is_load_complete", "0,");
        xVar.a("35destination", "0,");
        StringBuilder sb9 = new StringBuilder();
        sb9.append(zE4 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(strV0) : 0);
        sb9.append(",");
        xVar.a("36chatroom_membercount", sb9.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdVideoStatistic", "report snsad_video_action: " + xVar.c(), null);
        ((rq3.p) ((cw3.b0) bv4.n0.c(cw3.b0.class))).da(12990, xVar);
    }

    public static boolean b(com.tencent.mm.storage.i8 i8Var, PString pString, PString pString2) {
        u26 u26Var;
        if (i8Var.getType() == 62) {
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String strI0 = i8Var.I0();
            ((gb0.i1) v0Var).getClass();
            aw0.t2 t2VarG = aw0.b3.g(strI0);
            if (t2VarG == null || (u26Var = t2VarG.E) == null || com.tencent.mm.sdk.platformtools.x8.K0(u26Var.f411255m)) {
                return false;
            }
            pString.value = u26Var.f411256n;
            pString2.value = u26Var.f411255m;
            return true;
        }
        if (i8Var.getType() == 49) {
            boolean zE4 = com.tencent.mm.storage.d3.E4(i8Var.V0());
            String strJ = i8Var.j();
            if (zE4 && i8Var.j() != null && i8Var.J0() == 0) {
                strJ = nt0.g9.u(i8Var.j());
            }
            rn0.q qVarU = rn0.q.u(strJ);
            if (qVarU != null && qVarU.f347435i == 4 && !com.tencent.mm.sdk.platformtools.x8.K0(qVarU.X1)) {
                pString.value = qVarU.f347422e2;
                pString2.value = qVarU.f347418d2;
                return true;
            }
        }
        return false;
    }

    public static void c(c cVar, d dVar, com.tencent.mm.storage.i8 i8Var, int i16) {
        PString pString = new PString();
        PString pString2 = new PString();
        if (b(i8Var, pString, pString2)) {
            String str = pString.value;
            String str2 = pString2.value;
            String strV0 = i8Var.V0();
            boolean zE4 = com.tencent.mm.storage.d3.E4(strV0);
            String strS = i8Var.J0() == 1 ? nt0.w1.s() : zE4 ? nt0.g9.s(i8Var.j()) : strV0;
            tv0.x xVar = new tv0.x();
            xVar.a("20source_publishid", str + ",");
            xVar.a("21uxinfo", str2 + ",");
            StringBuilder sb6 = new StringBuilder();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(System.currentTimeMillis());
            sb6.append(",");
            xVar.a("22clienttime", sb6.toString());
            xVar.a("23video_statu", dVar.f188428d + ",");
            StringBuilder sb7 = new StringBuilder();
            sb7.append(i8Var.getType() != 62 ? 2 : 1);
            sb7.append(",");
            xVar.a("24source_type", sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            sb8.append(zE4 ? 4 : 3);
            sb8.append(",");
            xVar.a("25scene", sb8.toString());
            xVar.a("26action_type", cVar.f186870d + ",");
            xVar.a("27scene_chatname", strV0 + ",");
            xVar.a("28scene_username", strS + ",");
            xVar.a("29curr_publishid", ",");
            xVar.a("30curr_msgid", i8Var.P0() + ",");
            xVar.a("31curr_favid", "0,");
            StringBuilder sb9 = new StringBuilder();
            sb9.append(zE4 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(strV0) : 0);
            sb9.append(",");
            xVar.a("32chatroom_membercount", sb9.toString());
            xVar.a("33chatroom_toMemberCount", i16 + ",");
            StringBuilder sb10 = new StringBuilder("report snsad_video_spread: ");
            sb10.append(xVar.c());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdVideoStatistic", sb10.toString(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12991, xVar);
        }
    }
}
