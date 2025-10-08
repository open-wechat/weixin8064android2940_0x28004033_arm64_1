package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pp2.k4;

/* loaded from: classes4.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k4 f284923d;

    /* renamed from: e */
    public final /* synthetic */ n0 f284924e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(k4 k4Var, n0 n0Var) {
        super(0);
        this.f284923d = k4Var;
        this.f284924e = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$asyncReleasePlayer$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$asyncReleasePlayer$1");
        k4 k4Var = this.f284923d;
        if (k4Var != null) {
            k4Var.c();
        }
        if (k4Var != null) {
            k4Var.b();
        }
        this.f284924e.x("MicroMsg.Improve.FinderMediaTimelineItem", "asyncReleasePlayer " + k4Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$asyncReleasePlayer$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderMediaImproveTimelineItem$asyncReleasePlayer$1");
        return f0Var;
    }
}
