package tz3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f368387e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(FlexibleVideoView flexibleVideoView, int i16) {
        super(1);
        this.f368386d = flexibleVideoView;
        this.f368387e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$seek$1");
        c74.d report = (c74.d) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$seek$1");
        kotlin.jvm.internal.o.g(report, "$this$report");
        report.j((int) this.f368386d.getCurrentPositionMs(), this.f368387e);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$seek$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$seek$1");
        return f0Var;
    }
}
