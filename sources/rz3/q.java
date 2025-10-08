package rz3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.l8;
import nt0.w1;
import ph5.c1;
import pw3.x0;
import y00.p0;
import y00.q0;

/* loaded from: classes4.dex */
public final class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p0 f351210d;

    /* renamed from: e */
    public final /* synthetic */ ImproveFinderTierView f351211e;

    /* renamed from: f */
    public final /* synthetic */ int f351212f;

    public q(p0 p0Var, ImproveFinderTierView improveFinderTierView, int i16) {
        this.f351210d = p0Var;
        this.f351211e = improveFinderTierView;
        this.f351212f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView$updateReport$1");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        lf0.g gVarIa = ((l8) ((q0) bv4.n0.c(q0.class))).Ia(this.f351210d);
        ImproveFinderTierView improveFinderTierView = this.f351211e;
        SnsMethodCalculate.markStartTimeMs("access$calculateFrontSnsId", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        improveFinderTierView.getClass();
        SnsMethodCalculate.markStartTimeMs("calculateFrontSnsId", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        String strT0 = x0.t0(l4.ic().p3(0L, 1, true));
        kotlin.jvm.internal.o.f(strT0, "longToString(...)");
        SnsMethodCalculate.markEndTimeMs("calculateFrontSnsId", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        SnsMethodCalculate.markEndTimeMs("access$calculateFrontSnsId", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        SnsMethodCalculate.markStartTimeMs("access$showUserNameStr", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        improveFinderTierView.getClass();
        SnsMethodCalculate.markStartTimeMs("showUserNameStr", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        String strOptString = gVarIa.optString("show_username", "null");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        String strR = wk5.i0.r(strOptString, "#", "|", false);
        m2.j("MicroMsg.ImproveFinderTierView", "report key:show_username value:".concat(strR), null);
        oh5.l lVar = new oh5.l("show_username", strR);
        SnsMethodCalculate.markEndTimeMs("showUserNameStr", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        SnsMethodCalculate.markEndTimeMs("access$showUserNameStr", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        SnsMethodCalculate.markStartTimeMs("access$isToResume$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        boolean z16 = improveFinderTierView.f159228d;
        SnsMethodCalculate.markEndTimeMs("access$isToResume$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView");
        kq1.a aVar = (kq1.a) vVar;
        aVar.Xd(improveFinderTierView, c1.j(ImproveFinderTierView.c(improveFinderTierView, gVarIa, "contenttype"), ImproveFinderTierView.c(improveFinderTierView, gVarIa, "friend_like_count"), ImproveFinderTierView.c(improveFinderTierView, gVarIa, "if_show_less"), ImproveFinderTierView.c(improveFinderTierView, gVarIa, "if_show_remarks"), ImproveFinderTierView.c(improveFinderTierView, gVarIa, "next_page_type"), ImproveFinderTierView.d(improveFinderTierView, gVarIa, "next_page_feedid"), ImproveFinderTierView.d(improveFinderTierView, gVarIa, "finder_context_id"), new oh5.l("before_show_feedid", strT0), new oh5.l("appear_index", Integer.valueOf(this.f351212f - 1)), ImproveFinderTierView.d(improveFinderTierView, gVarIa, "reportext"), new oh5.l("enter_publishid", ImproveFinderTierView.a(improveFinderTierView)), ImproveFinderTierView.d(improveFinderTierView, gVarIa, "show_content"), new oh5.l("enter_username", w1.s()), ImproveFinderTierView.d(improveFinderTierView, gVarIa, "send_content"), ImproveFinderTierView.d(improveFinderTierView, gVarIa, "tips_uuid"), lVar, new oh5.l("is_cached_page", Integer.valueOf(z16 ? 1 : 0)), ImproveFinderTierView.c(improveFinderTierView, gVarIa, "show_style"), new oh5.l("req_type", Integer.valueOf(ImproveFinderTierView.b(improveFinderTierView))), new oh5.l("timeline_session_id", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa())));
        aVar.pe(improveFinderTierView, "moments_finder_recommendation");
        aVar.ae(improveFinderTierView, 128, 28620);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView$updateReport$1");
    }
}
