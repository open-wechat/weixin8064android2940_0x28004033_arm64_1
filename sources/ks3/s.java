package ks3;

import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdThumbPlayerVideoView f293996d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AdThumbPlayerVideoView adThumbPlayerVideoView) {
        super(1);
        this.f293996d = adThumbPlayerVideoView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$setResourceDownloader$2");
        c74.d report = (c74.d) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$setResourceDownloader$2");
        kotlin.jvm.internal.o.g(report, "$this$report");
        int i16 = AdThumbPlayerVideoView.I;
        SnsMethodCalculate.markStartTimeMs("access$getVideoPath$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        String str = this.f293996d.f153296m;
        SnsMethodCalculate.markEndTimeMs("access$getVideoPath$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView");
        report.o(true, str);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$setResourceDownloader$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdThumbPlayerVideoView$setResourceDownloader$2");
        return f0Var;
    }
}
