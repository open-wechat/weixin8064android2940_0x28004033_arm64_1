package rz3;

import com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveFinderTierView f351213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ImproveFinderTierView improveFinderTierView) {
        super(0);
        this.f351213d = improveFinderTierView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView$updateVisibility$ret$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView$updateVisibility$ret$1");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        ((kq1.a) vVar).Wd(this.f351213d, "click_timestamp", Long.valueOf(System.currentTimeMillis()));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView$updateVisibility$ret$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveFinderTierView$updateVisibility$ret$1");
        return f0Var;
    }
}
