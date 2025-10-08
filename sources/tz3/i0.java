package tz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f368354d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f368355e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f368356f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(int i16, long j16, long j17) {
        super(1);
        this.f368354d = i16;
        this.f368355e = j16;
        this.f368356f = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$1");
        c74.d report = (c74.d) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$1");
        kotlin.jvm.internal.o.g(report, "$this$report");
        report.x(this.f368354d, this.f368355e, this.f368356f);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$onInfo$1");
        return f0Var;
    }
}
