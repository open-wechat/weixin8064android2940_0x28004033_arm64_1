package kx3;

import bv4.n0;
import com.tencent.mm.plugin.sns.storage.q1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.l;
import ph5.b1;
import ph5.c1;
import pw3.x0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f294493a = new b();

    public final void a(boolean z16, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("reportSnsPostBottomSheetClk", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        String strL = x0.l();
        m2.j("MicroMsg.SnsSpring33050Reporter", "reportSnsPostBottomSheetClk >> " + z16 + " action: " + i16 + " sessionId: " + strL + " scene: " + i17, null);
        ((kq1.a) ((v) n0.c(v.class))).yc("sns_post_actionsheet", "view_clk", c1.j(new l("is_red_dot", Integer.valueOf(z16 ? 1 : 0)), new l("actionsheet_opt", Integer.valueOf(i16 == dz3.d.f217572e.h() ? 0 : i16 == dz3.d.f217574g.h() ? 1 : i16 == dz3.d.f217573f.h() ? 2 : i16 == dz3.d.f217577m.h() ? 6 : -1)), new l("post_session_id", strL), new l("sns_scene", Integer.valueOf(i17))), 33050);
        SnsMethodCalculate.markEndTimeMs("reportSnsPostBottomSheetClk", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
    }

    public final void b(boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportSnsPostBottomSheetExp", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        m2.j("MicroMsg.SnsSpring33050Reporter", "isShowRedDot >> " + z16 + " scene: " + i16, null);
        ((kq1.a) ((v) n0.c(v.class))).yc("sns_post_actionsheet", "view_exp", c1.j(new l("is_red_dot", Integer.valueOf(z16 ? 1 : 0)), new l("sns_scene", Integer.valueOf(i16))), 33050);
        SnsMethodCalculate.markEndTimeMs("reportSnsPostBottomSheetExp", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
    }

    public final void c(boolean z16, String eventId, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportSnsTimelineCameraEntrance", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        o.g(eventId, "eventId");
        m2.j("MicroMsg.SnsSpring33050Reporter", "reportSnsTimelineCameraEntrance >> isShowRedDot: " + z16 + " eventId: " + eventId + " scene: " + i16, null);
        ((kq1.a) ((v) n0.c(v.class))).yc("sns_camera", eventId, c1.j(new l("is_red_dot", Integer.valueOf(z16 ? 1 : 0)), new l("sns_scene", Integer.valueOf(i16))), 33050);
        SnsMethodCalculate.markEndTimeMs("reportSnsTimelineCameraEntrance", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
    }

    public final void d(String eventId) {
        SnsMethodCalculate.markStartTimeMs("reportSnsUploadBtn", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        o.g(eventId, "eventId");
        String strL = x0.l();
        m2.j("MicroMsg.SnsSpring33050Reporter", "reportSnsUploadBtn >> " + eventId + " postSessionId: " + strL, null);
        ((kq1.a) ((v) n0.c(v.class))).yc("sns_post_btn", eventId, b1.d(new l("post_session_id", strL)), 33050);
        SnsMethodCalculate.markEndTimeMs("reportSnsUploadBtn", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
    }

    public final void e(String eventId, String feedId, q1 comment, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("reportSnsYearCallBtn", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        o.g(eventId, "eventId");
        o.g(feedId, "feedId");
        o.g(comment, "comment");
        m2.j("MicroMsg.SnsSpring33050Reporter", "reportSnsYearCallBtn >> feedId: " + feedId + " eventId: " + eventId + " isWished: " + z16, null);
        ((kq1.a) ((v) n0.c(v.class))).yc("pay_new_year_call", eventId, c1.j(new l("sns_feed_id", feedId), new l("sns_notice_usr", comment.field_talker), new l("sns_notice_cid", String.valueOf(comment.S)), new l("return_state", Integer.valueOf(z16 ? 1 : 0))), 33050);
        SnsMethodCalculate.markEndTimeMs("reportSnsYearCallBtn", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
    }

    public final void f(String eventId, String feedId, q1 comment, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("reportSnsYearCallMsg", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        o.g(eventId, "eventId");
        o.g(feedId, "feedId");
        o.g(comment, "comment");
        if (comment.field_type == 22) {
            m2.j("MicroMsg.SnsSpring33050Reporter", "reportSnsYearCallMsg >> feedId: " + feedId + " eventId: " + eventId, null);
            ((kq1.a) ((v) n0.c(v.class))).yc("pay_new_year_call_msg", eventId, c1.j(new l("sns_feed_id", feedId), new l("sns_notice_usr", comment.field_talker), new l("sns_notice_cid", String.valueOf(comment.S)), new l("is_tag_expired", Integer.valueOf(z16 ? 1 : 0))), 33050);
        }
        SnsMethodCalculate.markEndTimeMs("reportSnsYearCallMsg", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
    }

    public final void g(String eventId, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportWsFoldSettingActionSheet", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        o.g(eventId, "eventId");
        m2.j("MicroMsg.SnsSpring33050Reporter", "reportWsFoldSettingActionSheet >> " + eventId + ", fold_btn_type >> " + i16, null);
        ((kq1.a) ((v) n0.c(v.class))).yc("sns_fold_sheet_btn", eventId, b1.d(new l("fold_btn_type", Integer.valueOf(i16))), 33050);
        SnsMethodCalculate.markEndTimeMs("reportWsFoldSettingActionSheet", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
    }
}
