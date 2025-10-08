package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.SnsCommentReportStruct;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsCommentUI;
import com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.lv5;
import wq4.mv5;
import wq4.tv5;
import wq4.vu5;

/* loaded from: classes4.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public static final o2 f161372a = new o2();

    public final void a(HashMap map, IEmojiInfo iEmojiInfo) {
        SnsMethodCalculate.markStartTimeMs("fillEmoticonData", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        String strQ = iEmojiInfo.Q();
        if (strQ == null) {
            strQ = "";
        }
        map.put("emoticon_activityid", strQ);
        String md52 = iEmojiInfo.getMd5();
        if (md52 == null) {
            md52 = "";
        }
        map.put("emoticon_md5", md52);
        String strJ1 = iEmojiInfo.j1();
        if (strJ1 == null) {
            strJ1 = "";
        }
        map.put("emoticon_desingerid", strJ1);
        String groupId = iEmojiInfo.getGroupId();
        map.put("emoticon_productid", groupId != null ? groupId : "");
        SnsMethodCalculate.markEndTimeMs("fillEmoticonData", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final int b(Context context) {
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        int i16 = context instanceof ImproveSnsTimelineUI ? true : context instanceof SnsWsFoldDetailUI ? true : context instanceof SnsWsFoldDetailUIV3 ? 1 : context instanceof SnsCommentDetailUI ? 3 : context instanceof SnsCommentUI ? 2 : 0;
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        return i16;
    }

    public final void c(View view, String id6, Map params) {
        SnsMethodCalculate.markStartTimeMs("makeCommentContentReport", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(params, "params");
        lq1.a.h(view, id6);
        lq1.a.j(view, params);
        lq1.a.k(view, 40, 33050);
        SnsMethodCalculate.markEndTimeMs("makeCommentContentReport", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void d(View view, String id6, Map params) {
        SnsMethodCalculate.markStartTimeMs("makeCommentIconReport", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(params, "params");
        lq1.a.h(view, id6);
        lq1.a.j(view, params);
        lq1.a.k(view, 40, 33050);
        SnsMethodCalculate.markEndTimeMs("makeCommentIconReport", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void e(vu5 actionGroup, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("reportCommentPostError", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(actionGroup, "actionGroup");
        SnsCommentReportStruct snsCommentReportStruct = new SnsCommentReportStruct();
        snsCommentReportStruct.f57580d = snsCommentReportStruct.b("FeedId", pw3.x0.t0(actionGroup.f412866d), true);
        SnsMethodCalculate.markStartTimeMs("getCommentType", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        int i18 = actionGroup.f412868f.f411985z;
        int i19 = i18 != 1 ? i18 != 2 ? 1 : 3 : 2;
        SnsMethodCalculate.markEndTimeMs("getCommentType", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        snsCommentReportStruct.f57582f = i19;
        snsCommentReportStruct.f57583g = 1;
        LinkedList SnsEmojiInfo = actionGroup.f412868f.f411982w;
        kotlin.jvm.internal.o.f(SnsEmojiInfo, "SnsEmojiInfo");
        if (!SnsEmojiInfo.isEmpty()) {
            tv5 tv5Var = (tv5) actionGroup.f412868f.f411982w.getFirst();
            snsCommentReportStruct.f57585i = snsCommentReportStruct.b("EmojiMd5", tv5Var.f411099d, true);
            snsCommentReportStruct.f57587k = tv5Var.f411101f;
            snsCommentReportStruct.f57588l = tv5Var.f411102g;
        } else {
            LinkedList SnsCommentImageInfo = actionGroup.f412868f.B;
            kotlin.jvm.internal.o.f(SnsCommentImageInfo, "SnsCommentImageInfo");
            if (!SnsCommentImageInfo.isEmpty()) {
                lv5 lv5Var = (lv5) actionGroup.f412868f.B.getFirst();
                snsCommentReportStruct.f57586j = snsCommentReportStruct.b("MediaId", lv5Var.f404465t, true);
                snsCommentReportStruct.f57587k = lv5Var.f404454f;
                snsCommentReportStruct.f57588l = lv5Var.f404455g;
            }
        }
        snsCommentReportStruct.f57584h = i16;
        snsCommentReportStruct.f57589m = i17;
        snsCommentReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("reportCommentPostError", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void f(String snsId, mv5 comment, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportCommentShowFail", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        kotlin.jvm.internal.o.g(comment, "comment");
        SnsCommentReportStruct snsCommentReportStruct = new SnsCommentReportStruct();
        snsCommentReportStruct.f57580d = snsCommentReportStruct.b("FeedId", snsId, true);
        snsCommentReportStruct.f57581e = snsCommentReportStruct.b("CommentId", String.valueOf(comment.f405210m), true);
        SnsMethodCalculate.markStartTimeMs("getCommentType", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        int i17 = comment.f405222y;
        int i18 = i17 != 1 ? i17 != 2 ? 1 : 3 : 2;
        SnsMethodCalculate.markEndTimeMs("getCommentType", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        snsCommentReportStruct.f57582f = i18;
        snsCommentReportStruct.f57583g = 2;
        LinkedList SnsEmojiInfo = comment.f405218u;
        kotlin.jvm.internal.o.f(SnsEmojiInfo, "SnsEmojiInfo");
        if (!SnsEmojiInfo.isEmpty()) {
            tv5 tv5Var = (tv5) comment.f405218u.getFirst();
            snsCommentReportStruct.f57585i = snsCommentReportStruct.b("EmojiMd5", tv5Var.f411099d, true);
            snsCommentReportStruct.f57587k = tv5Var.f411101f;
            snsCommentReportStruct.f57588l = tv5Var.f411102g;
        } else {
            LinkedList SnsCommentImageInfo = comment.A;
            kotlin.jvm.internal.o.f(SnsCommentImageInfo, "SnsCommentImageInfo");
            if (!SnsCommentImageInfo.isEmpty()) {
                lv5 lv5Var = (lv5) comment.A.getFirst();
                snsCommentReportStruct.f57586j = snsCommentReportStruct.b("MediaId", lv5Var.f404465t, true);
                snsCommentReportStruct.f57587k = lv5Var.f404454f;
                snsCommentReportStruct.f57588l = lv5Var.f404455g;
            }
        }
        snsCommentReportStruct.f57584h = i16;
        snsCommentReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("reportCommentShowFail", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void g(String viewId, String eventId, Map params) {
        SnsMethodCalculate.markStartTimeMs("reportCustomViewEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(params, "params");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc(viewId, eventId, params, 33050);
        SnsMethodCalculate.markEndTimeMs("reportCustomViewEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void h(IEmojiInfo iEmojiInfo, int i16, String feedId, String commentId) {
        String strSa;
        SnsMethodCalculate.markStartTimeMs("reportEmoticonAdd", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(commentId, "commentId");
        HashMap map = new HashMap();
        if (iEmojiInfo != null) {
            f161372a.a(map, iEmojiInfo);
        }
        map.put("sns_scene", Integer.valueOf(i16));
        if (i16 == 1) {
            strSa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa();
        } else {
            String snsAlbumSessionId = pw3.x0.f331600d;
            kotlin.jvm.internal.o.f(snsAlbumSessionId, "snsAlbumSessionId");
            strSa = snsAlbumSessionId.length() > 0 ? pw3.x0.f331600d : ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa();
        }
        kotlin.jvm.internal.o.d(strSa);
        map.put("sessionid_sns", strSa);
        map.put("sns_cmt_id", commentId);
        map.put("sns_feed_id", feedId);
        g("cmt_emo_add", "view_clk", map);
        SnsMethodCalculate.markEndTimeMs("reportEmoticonAdd", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void i(String eventId, mv5 snsCommentInfo, String feedId) {
        SnsMethodCalculate.markStartTimeMs("reportMsgThumbNail", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(snsCommentInfo, "snsCommentInfo");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        HashMap map = new HashMap();
        map.put("sns_cmt_type", Integer.valueOf(snsCommentInfo.f405222y));
        map.put("sns_feed_id", feedId);
        map.put("sns_cmt_id", String.valueOf(snsCommentInfo.f405210m));
        String str = snsCommentInfo.f405208h;
        map.put("sns_cmt_text_length", Integer.valueOf(str != null ? str.length() : 0));
        g("sns_msg_thumbnail", eventId, map);
        SnsMethodCalculate.markEndTimeMs("reportMsgThumbNail", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void j(String eventId, String snsFeedId, int i16, int i17, int i18, String str) {
        SnsMethodCalculate.markStartTimeMs("reportSnsMsg", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        kotlin.jvm.internal.o.g(snsFeedId, "snsFeedId");
        HashMap map = new HashMap();
        map.put("sns_cmt_id", String.valueOf(i18));
        map.put("sns_feed_id", snsFeedId);
        map.put("msg_type", Integer.valueOf(i16));
        if (i16 == 2) {
            map.put("sns_cmt_type", Integer.valueOf(i17));
            map.put("sns_cmt_text_length", Integer.valueOf(str != null ? str.length() : 0));
        }
        g("sns_msg", eventId, map);
        SnsMethodCalculate.markEndTimeMs("reportSnsMsg", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void k(View contentView, View cancelView, ny3.a contentData, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(contentView, "contentView");
        kotlin.jvm.internal.o.g(cancelView, "cancelView");
        kotlin.jvm.internal.o.g(contentData, "contentData");
        HashMap map = new HashMap();
        map.put("is_1st_select", Integer.valueOf(z16 ? 1 : 2));
        if (contentData.a() == 1) {
            IEmojiInfo iEmojiInfoB = contentData.b();
            if (iEmojiInfoB != null) {
                map.put("sns_cmt_bub_type", 1);
                f161372a.a(map, iEmojiInfoB);
            }
        } else if (contentData.a() == 2) {
            map.put("sns_cmt_bub_type", 2);
            map.put("emoticon_activityid", "");
            map.put("emoticon_md5", "");
            map.put("emoticon_desingerid", "");
            map.put("emoticon_productid", "");
        }
        lq1.a.j(contentView, map);
        lq1.a.j(cancelView, map);
        SnsMethodCalculate.markEndTimeMs("updateParam", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }

    public final void l(View view, String key, Object value) {
        SnsMethodCalculate.markStartTimeMs("updateViewParam", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        lq1.a.i(view, key, value);
        SnsMethodCalculate.markEndTimeMs("updateViewParam", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
    }
}
