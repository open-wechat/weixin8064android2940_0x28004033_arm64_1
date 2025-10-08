package mt3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.t26;

/* loaded from: classes4.dex */
public abstract class s1 {
    public static void a(o1 o1Var, n1 n1Var, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("actionReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("actionReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
            return;
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        LinkedList linkedList = timeLine.ContentObj.f408750h;
        if (linkedList != null && !linkedList.isEmpty() && ((timeLine.ContentObj.f408747e == 15 && snsInfo.isAd()) || timeLine.ContentObj.f408747e == 18)) {
            if (snsInfo.isAd() && timeLine.ContentObj.f408747e == 15) {
                ADInfo atAdInfo = i16 == 2 ? snsInfo.getAtAdInfo() : snsInfo.getAdInfo();
                if (atAdInfo != null) {
                    timeLine.streamvideo.f410423m = atAdInfo.uxInfo;
                }
                timeLine.streamvideo.f410424n = timeLine.Id;
            }
            tv0.x xVar = new tv0.x();
            xVar.a("20source_publishid", timeLine.streamvideo.f410424n + ",");
            xVar.a("21uxinfo", timeLine.streamvideo.f410423m + ",");
            StringBuilder sb6 = new StringBuilder();
            boolean z16 = x8.f182599a;
            sb6.append(System.currentTimeMillis());
            sb6.append(",");
            xVar.a("22clienttime", sb6.toString());
            xVar.a("23video_statu", ",");
            StringBuilder sb7 = new StringBuilder();
            sb7.append(timeLine.ContentObj.f408747e == 15 ? 1 : 2);
            sb7.append(",");
            xVar.a("24source_type", sb7.toString());
            xVar.a("25scene", o1Var.f306781d + ",");
            StringBuilder sb8 = new StringBuilder();
            n1 n1Var2 = n1.PlayIcon;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
            int i17 = n1Var.f306760d;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
            sb8.append(i17);
            sb8.append(",");
            xVar.a("26action_type", sb8.toString());
            xVar.a("27scene_chatname", ",");
            xVar.a("28scene_username", timeLine.UserName + ",");
            xVar.a("29curr_publishid", timeLine.Id + ",");
            xVar.a("30curr_msgid", "0,");
            xVar.a("31curr_favid", "0,");
            xVar.a("32elapsed_time", "0,");
            xVar.a("33load_time", "0,");
            xVar.a("34is_load_complete", "0,");
            xVar.a("35destination", "0,");
            xVar.a("36chatroom_membercount", "0,");
            com.tencent.mm.modelstat.n0.a(timeLine.statExtStr, xVar);
            m2.j("MicroMsg.SnsVideoStatistic", "report snsad_video_action: " + xVar.c(), null);
            ((rq3.p) ((cw3.b0) bv4.n0.c(cw3.b0.class))).da(12990, xVar);
        }
        SnsMethodCalculate.markEndTimeMs("actionReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
    }

    public static void b(n1 n1Var, String str, String str2, int i16, int i17, String str3, String str4, String str5, long j16, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("actionReportInVideoUI", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
        tv0.x xVar = new tv0.x();
        xVar.a("20source_publishid", str + ",");
        xVar.a("21uxinfo", str2 + ",");
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(",");
        xVar.a("22clienttime", sb6.toString());
        xVar.a("23video_statu", ",");
        xVar.a("24source_type", i16 + ",");
        xVar.a("25scene", i17 + ",");
        StringBuilder sb7 = new StringBuilder();
        n1 n1Var2 = n1.PlayIcon;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
        int i26 = n1Var.f306760d;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$EActionActionType");
        sb7.append(i26);
        sb7.append(",");
        xVar.a("26action_type", sb7.toString());
        xVar.a("27scene_chatname", str4 + ",");
        xVar.a("28scene_username", str3 + ",");
        xVar.a("29curr_publishid", str5 + ",");
        xVar.a("30curr_msgid", j16 + ",");
        xVar.a("31curr_favid", i18 + ",");
        xVar.a("32elapsed_time", "0,");
        xVar.a("33load_time", "0,");
        xVar.a("34is_load_complete", "0,");
        xVar.a("35destination", "0,");
        xVar.a("36chatroom_membercount", i19 + ",");
        p0.c(str5, xVar);
        m2.j("MicroMsg.SnsVideoStatistic", "report snsad_video_action: " + xVar.c(), null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12990, xVar);
        SnsMethodCalculate.markEndTimeMs("actionReportInVideoUI", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
    }

    public static void c(SnsInfo snsInfo, boolean z16, boolean z17, int i16) {
        SnsMethodCalculate.markStartTimeMs("exposureReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("exposureReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
            return;
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        LinkedList linkedList = timeLine.ContentObj.f408750h;
        if (linkedList != null && !linkedList.isEmpty() && ((timeLine.ContentObj.f408747e == 15 && snsInfo.isAd()) || timeLine.ContentObj.f408747e == 18)) {
            int i17 = 2;
            if (snsInfo.isAd() && timeLine.ContentObj.f408747e == 15) {
                ADInfo atAdInfo = i16 == 2 ? snsInfo.getAtAdInfo() : snsInfo.getAdInfo();
                t26 t26Var = timeLine.streamvideo;
                t26Var.f410423m = atAdInfo.uxInfo;
                t26Var.f410424n = timeLine.Id;
            }
            tv0.x xVar = new tv0.x();
            xVar.a("20source_publishid", timeLine.streamvideo.f410424n + ",");
            xVar.a("21uxinfo", timeLine.streamvideo.f410423m + ",");
            StringBuilder sb6 = new StringBuilder();
            boolean z18 = x8.f182599a;
            sb6.append(System.currentTimeMillis());
            sb6.append(",");
            xVar.a("22clienttime", sb6.toString());
            StringBuilder sb7 = new StringBuilder();
            sb7.append(timeLine.ContentObj.f408747e == 15 ? 1 : 2);
            sb7.append(",");
            xVar.a("23souce_type", sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            if (z16) {
                i17 = 6;
            } else if (timeLine.ContentObj.f408747e == 15) {
                i17 = 1;
            }
            sb8.append(i17);
            sb8.append(",");
            xVar.a("24scene", sb8.toString());
            xVar.a("25scene_chatname", ",");
            xVar.a("26scene_username", timeLine.UserName + ",");
            xVar.a("27curr_publishid", timeLine.Id + ",");
            xVar.a("28curr_msgid", ",");
            xVar.a("29curr_favid", "0,");
            xVar.a("30isdownload", (z17 ? 1 : 0) + ",");
            xVar.a("31chatroom_membercount", "0,");
            com.tencent.mm.modelstat.n0.a(timeLine.statExtStr, xVar);
            m2.j("MicroMsg.SnsVideoStatistic", "report snsad_video_exposure: " + xVar.c(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12989, xVar);
        }
        SnsMethodCalculate.markEndTimeMs("exposureReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
    }

    public static void d(q1 q1Var, p1 p1Var, r1 r1Var, int i16, SnsInfo snsInfo, int i17) {
        SnsMethodCalculate.markStartTimeMs("spreadReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("spreadReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
            return;
        }
        TimeLineObject timeLine = snsInfo.getTimeLine();
        LinkedList linkedList = timeLine.ContentObj.f408750h;
        if (linkedList != null && !linkedList.isEmpty() && ((timeLine.ContentObj.f408747e == 15 && snsInfo.isAd()) || timeLine.ContentObj.f408747e == 18)) {
            if (snsInfo.isAd() && timeLine.ContentObj.f408747e == 15) {
                if ((i17 == 2 ? snsInfo.getAtAdInfo() : snsInfo.getAdInfo()) != null) {
                    timeLine.streamvideo.f410423m = snsInfo.getAdInfo().uxInfo;
                }
                timeLine.streamvideo.f410424n = timeLine.Id;
            }
            tv0.x xVar = new tv0.x();
            xVar.a("20source_publishid", timeLine.streamvideo.f410424n + ",");
            xVar.a("21uxinfo", timeLine.streamvideo.f410423m + ",");
            StringBuilder sb6 = new StringBuilder();
            boolean z16 = x8.f182599a;
            sb6.append(System.currentTimeMillis());
            sb6.append(",");
            xVar.a("22clienttime", sb6.toString());
            StringBuilder sb7 = new StringBuilder();
            r1 r1Var2 = r1.Samll;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadStatu");
            int i18 = r1Var.f306812d;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic$ESpreadStatu");
            sb7.append(i18);
            sb7.append(",");
            xVar.a("23video_statu", sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            sb8.append(timeLine.ContentObj.f408747e == 15 ? 1 : 2);
            sb8.append(",");
            xVar.a("24source_type", sb8.toString());
            xVar.a("25scene", q1Var.f306800d + ",");
            xVar.a("26action_type", p1Var.f306788d + ",");
            xVar.a("27scene_chatname", ",");
            xVar.a("28scene_username", timeLine.UserName + ",");
            xVar.a("29curr_publishid", timeLine.Id + ",");
            xVar.a("30curr_msgid", "0,");
            xVar.a("31curr_favid", "0,");
            xVar.a("32chatroom_membercount", "0,");
            xVar.a("33chatroom_toMemberCount", i16 + ",");
            com.tencent.mm.modelstat.n0.a(timeLine.statExtStr, xVar);
            m2.j("MicroMsg.SnsVideoStatistic", "report snsad_video_spread: " + xVar.c(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12991, xVar);
        }
        SnsMethodCalculate.markEndTimeMs("spreadReport", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
    }

    public static void e(p1 p1Var, String str, String str2, int i16, int i17, String str3, String str4, String str5, long j16, int i18, int i19, int i26) {
        SnsMethodCalculate.markStartTimeMs("spreadReportInVideoUI", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
        tv0.x xVar = new tv0.x();
        xVar.a("20source_publishid", str + ",");
        xVar.a("21uxinfo", str2 + ",");
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(",");
        xVar.a("22clienttime", sb6.toString());
        xVar.a("23video_statu", "3,");
        xVar.a("24source_type", i16 + ",");
        xVar.a("25scene", i17 + ",");
        xVar.a("26action_type", p1Var.f306788d + ",");
        xVar.a("27scene_chatname", str4 + ",");
        xVar.a("28scene_username", str3 + ",");
        xVar.a("29curr_publishid", str5 + ",");
        xVar.a("30curr_msgid", j16 + ",");
        xVar.a("31curr_favid", i18 + ",");
        xVar.a("32chatroom_membercount", i19 + ",");
        xVar.a("33chatroom_toMemberCount", i26 + ",");
        StringBuilder sb7 = new StringBuilder("report snsad_video_spread: ");
        sb7.append(xVar.c());
        m2.j("MicroMsg.SnsVideoStatistic", sb7.toString(), null);
        p0.c(str5, xVar);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12991, xVar);
        SnsMethodCalculate.markEndTimeMs("spreadReportInVideoUI", "com.tencent.mm.plugin.sns.ad.model.SnsVideoStatistic");
    }
}
