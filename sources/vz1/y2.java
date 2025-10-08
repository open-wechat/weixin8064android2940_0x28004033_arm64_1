package vz1;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.cl0;
import wq4.zk0;

/* loaded from: classes4.dex */
public abstract class y2 {
    public static void a(d2 d2Var) {
        zk0 zk0Var;
        cl0 cl0Var;
        LinkedList linkedList = d2Var.field_favProto.f410838f;
        if (linkedList == null || linkedList.isEmpty() || (cl0Var = (zk0Var = (zk0) d2Var.field_favProto.f410838f.getFirst()).F1) == null) {
            return;
        }
        tv0.x xVar = new tv0.x();
        xVar.a("20source_publishid", cl0Var.f396538n + ",");
        xVar.a("21uxinfo", cl0Var.f396537m + ",");
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(",");
        xVar.a("22clienttime", sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        sb7.append(d2Var.field_type == 16 ? 1 : 2);
        sb7.append(",");
        xVar.a("23source_type", sb7.toString());
        xVar.a("24scene", "5,");
        xVar.a("25scene_chatname", ",");
        xVar.a("26scene_username", d2Var.field_fromUser + ",");
        xVar.a("27curr_publishid", ",");
        xVar.a("28curr_msgid", "0,");
        xVar.a("29curr_favid", d2Var.field_id + ",");
        xVar.a("30isdownload", "0,");
        xVar.a("31chatroom_membercount", "0,");
        cw3.k0 k0Var = (cw3.k0) bv4.n0.c(cw3.k0.class);
        String str = zk0Var.I1;
        ((pq3.o4) k0Var).getClass();
        SnsMethodCalculate.markStartTimeMs("appendSourceAndSnsStatWithExt", "com.tencent.mm.plugin.sns.SnsStatService");
        com.tencent.mm.modelstat.n0.b(str, xVar);
        SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStatWithExt", "com.tencent.mm.plugin.sns.SnsStatService");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavVideoStatistic", "report snsad_video_exposure: " + xVar.c(), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12989, xVar);
    }

    public static void b(u2 u2Var, d2 d2Var) {
        cl0 cl0Var;
        LinkedList linkedList = d2Var.field_favProto.f410838f;
        if (linkedList == null || linkedList.isEmpty() || (cl0Var = ((zk0) d2Var.field_favProto.f410838f.getFirst()).F1) == null) {
            return;
        }
        tv0.x xVar = new tv0.x();
        xVar.a("20source_publishid", cl0Var.f396538n + ",");
        xVar.a("21uxinfo", cl0Var.f396537m + ",");
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(",");
        xVar.a("22clienttime", sb6.toString());
        xVar.a("23video_statu", ",");
        StringBuilder sb7 = new StringBuilder();
        sb7.append(d2Var.field_type == 16 ? 1 : 2);
        sb7.append(",");
        xVar.a("24source_type", sb7.toString());
        xVar.a("25scene", "5,");
        xVar.a("26action_type", u2Var.f387451d + ",");
        xVar.a("27scene_chatname", ",");
        xVar.a("28scene_username", d2Var.field_fromUser + ",");
        xVar.a("29curr_publishid", ",");
        xVar.a("30curr_msgid", "0,");
        xVar.a("31curr_favid", d2Var.field_id + ",");
        xVar.a("32elapsed_time", "0,");
        xVar.a("33load_time", "0,");
        xVar.a("34is_load_complete", "0,");
        xVar.a("35destination", "0,");
        xVar.a("36chatroom_membercount", "0,");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavVideoStatistic", "report snsad_video_action: " + xVar.c(), null);
        ((rq3.p) ((cw3.b0) bv4.n0.c(cw3.b0.class))).da(12990, xVar);
    }

    public static void c(w2 w2Var, d2 d2Var, x2 x2Var, int i16) {
        cl0 cl0Var;
        LinkedList linkedList = d2Var.field_favProto.f410838f;
        if (linkedList == null || linkedList.isEmpty() || (cl0Var = ((zk0) d2Var.field_favProto.f410838f.getFirst()).F1) == null) {
            return;
        }
        tv0.x xVar = new tv0.x();
        xVar.a("20source_publishid", cl0Var.f396538n + ",");
        xVar.a("21uxinfo", cl0Var.f396537m + ",");
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(",");
        xVar.a("22clienttime", sb6.toString());
        xVar.a("23video_statu", x2Var.f387475d + ",");
        StringBuilder sb7 = new StringBuilder();
        sb7.append(d2Var.field_type == 16 ? 1 : 2);
        sb7.append(",");
        xVar.a("24source_type", sb7.toString());
        xVar.a("25scene", "5,");
        xVar.a("26action_type", w2Var.f387470d + ",");
        xVar.a("27scene_chatname", ",");
        xVar.a("28scene_username", d2Var.field_fromUser + ",");
        xVar.a("29curr_publishid", ",");
        xVar.a("30curr_msgid", "0,");
        xVar.a("31curr_favid", d2Var.field_id + ",");
        xVar.a("32chatroom_membercount", "0,");
        xVar.a("33chatroom_toMemberCount", i16 + ",");
        StringBuilder sb8 = new StringBuilder("report snsad_video_spread: ");
        sb8.append(xVar.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavVideoStatistic", sb8.toString(), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12991, xVar);
    }
}
