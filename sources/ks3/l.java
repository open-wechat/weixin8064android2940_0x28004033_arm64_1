package ks3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f293981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f293982e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f293983f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i16, long j16, long j17) {
        super(1);
        this.f293981d = i16;
        this.f293982e = j16;
        this.f293983f = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners$onInfo$4");
        c74.d report = (c74.d) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners$onInfo$4");
        kotlin.jvm.internal.o.g(report, "$this$report");
        report.x(this.f293981d, this.f293982e, this.f293983f);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners$onInfo$4");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$PlayerListeners$onInfo$4");
        return f0Var;
    }
}
