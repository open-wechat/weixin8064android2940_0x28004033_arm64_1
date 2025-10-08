package ks3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f293994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f293995e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(int i16, double d16) {
        super(1);
        this.f293994d = i16;
        this.f293995e = d16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$seekTo$1");
        c74.d report = (c74.d) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$seekTo$1");
        kotlin.jvm.internal.o.g(report, "$this$report");
        report.j(this.f293994d, (int) this.f293995e);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$seekTo$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$seekTo$1");
        return f0Var;
    }
}
