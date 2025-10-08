package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.mw5;
import wq4.q84;
import wq4.r50;
import wq4.xd0;

/* loaded from: classes4.dex */
public final class kg {
    public kg(kotlin.jvm.internal.i iVar) {
    }

    public final void a(View view, int i16, SnsInfo snsInfo) {
        LinkedList linkedList;
        LinkedList linkedList2;
        SnsMethodCalculate.markStartTimeMs("bindCommentDetailEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        kotlin.jvm.internal.o.g(view, "view");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("bindCommentDetailEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        r50 r50Var = snsInfo.getTimeLine().ContentObj;
        if (((r50Var == null || (linkedList2 = r50Var.f408750h) == null) ? 0 : linkedList2.size()) <= i16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsEcsUploadHelper", "bindCommentDetailEcsMediaFeedReportInfo remove bind esc report " + view.hashCode(), null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Mb(view);
            SnsMethodCalculate.markEndTimeMs("bindCommentDetailEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        r50 r50Var2 = snsInfo.getTimeLine().ContentObj;
        q84 q84Var = (r50Var2 == null || (linkedList = r50Var2.f408750h) == null) ? null : (q84) linkedList.get(i16);
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("bindCommentDetailEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        mw5 mw5Var = q84Var.f408127x0;
        g(view, mw5Var != null ? mw5Var.f405228g : null, snsInfo.getUserName(), pw3.x0.t0(snsInfo.field_snsId));
        SnsMethodCalculate.markEndTimeMs("bindCommentDetailEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
    }

    public final void b(View view, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("bindCommentDetailEcsVideoFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        kotlin.jvm.internal.o.g(view, "view");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("bindCommentDetailEcsVideoFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        r50 r50Var = snsInfo.getTimeLine().ContentObj;
        xd0 xd0Var = r50Var != null ? r50Var.F : null;
        if (xd0Var == null) {
            SnsMethodCalculate.markEndTimeMs("bindCommentDetailEcsVideoFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        Map mapJ = ph5.c1.j(new oh5.l("sns_feed_id", pw3.x0.t0(snsInfo.field_snsId)), new oh5.l("sns_scene", 3), new oh5.l("sns_goods_name", xd0Var.f414219e), new oh5.l("sns_goods_id", xd0Var.f414220f), new oh5.l("sessionid_sns", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa()));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "sns_goods_video_btn");
        aVar.Xd(view, mapJ);
        aVar.ae(view, 40, 33050);
        SnsMethodCalculate.markEndTimeMs("bindCommentDetailEcsVideoFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
    }

    public final void c(View view, SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("bindEcsViewReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        kotlin.jvm.internal.o.g(view, "view");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("bindEcsViewReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        xd0 xd0Var = snsInfo.getTimeLine().ContentObj.F;
        Map mapJ = ph5.c1.j(new oh5.l("sns_objecttype", Integer.valueOf(snsInfo.getTimeLine().ContentObj.f408747e)), new oh5.l("username_sns", snsInfo.getUserName()), new oh5.l("publishid_sns", pw3.x0.t0(snsInfo.field_snsId)), new oh5.l("sns_feed_source", 4), new oh5.l("feed_tail_url", xd0Var.f414221g), new oh5.l("feed_tail_txt", xd0Var.f414219e), new oh5.l("sns_scene", Integer.valueOf(i16)), new oh5.l("sns_goods_name", xd0Var.f414219e), new oh5.l("sns_goods_id", xd0Var.f414220f), new oh5.l("sessionid_sns", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa()), new oh5.l("ecs_report_data", xd0Var.f414223i));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "sns_feed_tail");
        aVar.Xd(view, mapJ);
        aVar.ae(view, 40, 33050);
        SnsMethodCalculate.markEndTimeMs("bindEcsViewReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
    }

    public final void d(View view, int i16, nz3.p pVar) {
        LinkedList linkedList;
        LinkedList linkedList2;
        SnsMethodCalculate.markStartTimeMs("bindTimelineEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("bindTimelineEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("bindTimelineEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        r50 r50Var = pVar.m1().ContentObj;
        if (((r50Var == null || (linkedList2 = r50Var.f408750h) == null) ? 0 : linkedList2.size()) <= i16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsEcsUploadHelper", "bindTimelineEcsImageFeedReportInfo remove bind esc report " + view.hashCode(), null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Mb(view);
            SnsMethodCalculate.markEndTimeMs("bindTimelineEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        r50 r50Var2 = pVar.m1().ContentObj;
        q84 q84Var = (r50Var2 == null || (linkedList = r50Var2.f408750h) == null) ? null : (q84) linkedList.get(i16);
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("bindTimelineEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        mw5 mw5Var = q84Var.f408127x0;
        g(view, mw5Var != null ? mw5Var.f405228g : null, pVar.getUserName(), pVar.f1());
        SnsMethodCalculate.markEndTimeMs("bindTimelineEcsImageFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
    }

    public final void e(View view, nz3.p pVar) {
        SnsMethodCalculate.markStartTimeMs("bindTimelineEcsVideoFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        kotlin.jvm.internal.o.g(view, "view");
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("bindTimelineEcsVideoFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        r50 r50Var = pVar.m1().ContentObj;
        xd0 xd0Var = r50Var != null ? r50Var.F : null;
        if (xd0Var == null) {
            view.hashCode();
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Mb(view);
        } else {
            view.hashCode();
            Map mapJ = ph5.c1.j(new oh5.l("sns_feed_id", pVar.f1()), new oh5.l("sns_scene", 1), new oh5.l("sns_goods_name", xd0Var.f414219e), new oh5.l("sns_goods_id", xd0Var.f414220f), new oh5.l("sessionid_sns", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa()));
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(view, "sns_goods_video_btn");
            aVar.Xd(view, mapJ);
            aVar.ae(view, 40, 33050);
        }
        SnsMethodCalculate.markEndTimeMs("bindTimelineEcsVideoFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
    }

    public final void f(View view, int i16, xd0 xd0Var) {
        SnsMethodCalculate.markStartTimeMs("bindUploadUIEcsViewReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        kotlin.jvm.internal.o.g(view, "view");
        if (xd0Var == null) {
            SnsMethodCalculate.markEndTimeMs("bindUploadUIEcsViewReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        Object objL = rg0.j1.u().d().l(2, null);
        kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.String");
        Map mapJ = ph5.c1.j(new oh5.l("sns_objecttype", Integer.valueOf(i16)), new oh5.l("username_sns", (String) objL), new oh5.l("publishid_sns", ""), new oh5.l("sns_feed_source", 4), new oh5.l("feed_tail_url", xd0Var.f414221g), new oh5.l("feed_tail_txt", xd0Var.f414219e), new oh5.l("sns_scene", 4), new oh5.l("sns_goods_name", xd0Var.f414219e), new oh5.l("sns_goods_id", xd0Var.f414220f), new oh5.l("sessionid_sns", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa()));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "sns_feed_tail");
        aVar.Xd(view, mapJ);
        aVar.ae(view, 40, 33050);
        SnsMethodCalculate.markEndTimeMs("bindUploadUIEcsViewReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
    }

    public final void g(View view, String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("commonBindEcsMediaFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        if (str3 == null) {
            SnsMethodCalculate.markEndTimeMs("commonBindEcsMediaFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            view.hashCode();
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Mb(view);
        } else {
            Map mapK = ph5.c1.k(new oh5.l("card_id", str3), new oh5.l("shareUsername", str2), new oh5.l("biz_report_data", str), new oh5.l("share_scene", "3"));
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(view, "ecs_card_action");
            aVar.Xd(view, mapK);
            aVar.xd(view, 40, 12, false);
        }
        SnsMethodCalculate.markEndTimeMs("commonBindEcsMediaFeedReportInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
    }

    public final mw5 h(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("initSnsMediaEcsInfoByIntent", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        kotlin.jvm.internal.o.g(intent, "intent");
        byte[] bArrD = com.tencent.mm.sdk.platformtools.c2.d(intent, "sns_ecs_share_info");
        if (bArrD != null) {
            if (!(bArrD.length == 0)) {
                try {
                    xd0 xd0Var = new xd0();
                    xd0Var.parseFrom(bArrD);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(xd0Var.f414220f)) {
                        mw5 mw5Var = new mw5();
                        mw5Var.f405225d = xd0Var.f414220f;
                        SnsMethodCalculate.markEndTimeMs("initSnsMediaEcsInfoByIntent", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
                        return mw5Var;
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsEcsUploadHelper", "initSnsMediaEcsInfoByIntent exp:%s", e16.getLocalizedMessage());
                }
                SnsMethodCalculate.markEndTimeMs("initSnsMediaEcsInfoByIntent", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
                return null;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsEcsUploadHelper", "initSnsMediaEcsInfoByIntent invalid KEcsShareInfo", null);
        SnsMethodCalculate.markEndTimeMs("initSnsMediaEcsInfoByIntent", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        return null;
    }

    public final HashMap i(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("initSnsMediaEcsInfoMapByIntent", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
        kotlin.jvm.internal.o.g(intent, "intent");
        String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "sns_ecs_share_media_info_json_array");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            com.tencent.mm.sdk.platformtools.m2.e("MultiPicModelPc", "initSnsMediaEcsInfoByIntent invalid KEcsShareMediaInfo", null);
            SnsMethodCalculate.markEndTimeMs("initSnsMediaEcsInfoMapByIntent", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return null;
        }
        try {
            HashMap map = new HashMap();
            lf0.e eVar = new lf0.e(strL);
            int length = eVar.length();
            for (int i16 = 0; i16 < length; i16++) {
                lf0.g jSONObject = eVar.getJSONObject(i16);
                String strOptString = jSONObject.optString("localPath");
                mw5 mw5Var = new mw5();
                int i17 = 1;
                mw5Var.f405226e = jSONObject.optInt("bizType", 1);
                mw5Var.f405227f = jSONObject.optString("ecsJumpInfoBase64");
                mw5Var.f405228g = jSONObject.optString("reportData");
                if (!jSONObject.optBoolean("showDetailBtn")) {
                    i17 = 0;
                }
                mw5Var.f405229h = i17;
                map.put(strOptString, mw5Var);
            }
            SnsMethodCalculate.markEndTimeMs("initSnsMediaEcsInfoMapByIntent", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return map;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MultiPicModelPc", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("initSnsMediaEcsInfoMapByIntent", "com.tencent.mm.plugin.sns.ui.SnsEcsUploadHelper$Companion");
            return null;
        }
    }
}
