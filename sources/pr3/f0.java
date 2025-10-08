package pr3;

import com.tencent.mm.plugin.sns.ad.landingpage.component.view.AdLandingGeneralVideoWrapper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f330251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(m0 m0Var) {
        super(0);
        this.f330251d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adHalfScreenVideoHelper$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adHalfScreenVideoHelper$2");
        SnsMethodCalculate.markStartTimeMs("access$getAdLandingGeneralVideoWrapper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        m0 m0Var = this.f330251d;
        m0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getAdLandingGeneralVideoWrapper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        AdLandingGeneralVideoWrapper adLandingGeneralVideoWrapper = (AdLandingGeneralVideoWrapper) ((oh5.n) m0Var.f330309e).getValue();
        SnsMethodCalculate.markEndTimeMs("getAdLandingGeneralVideoWrapper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        SnsMethodCalculate.markEndTimeMs("access$getAdLandingGeneralVideoWrapper", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper");
        u0 u0Var = new u0(adLandingGeneralVideoWrapper, m0.a(m0Var));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adHalfScreenVideoHelper$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageHelper$adHalfScreenVideoHelper$2");
        return u0Var;
    }
}
