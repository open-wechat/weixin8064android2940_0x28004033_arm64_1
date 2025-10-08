package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public class a implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdAttitudeAttractView f272691d;

    public a(AdAttitudeAttractView adAttitudeAttractView) {
        this.f272691d = adAttitudeAttractView;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView$1");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView$1");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        AdAttitudeAttractView adAttitudeAttractView = this.f272691d;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView$1");
        try {
            adAttitudeAttractView.setVisibility(8);
            if (AdAttitudeAttractView.b(adAttitudeAttractView) != null && AdAttitudeAttractView.b(adAttitudeAttractView).H != null && AdAttitudeAttractView.b(adAttitudeAttractView).H.m()) {
                AdSocialAttitudeView adSocialAttitudeView = AdAttitudeAttractView.b(adAttitudeAttractView).H;
                adSocialAttitudeView.getClass();
                SnsMethodCalculate.markStartTimeMs("startPlayIconAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                adSocialAttitudeView.u(true);
                SnsMethodCalculate.markEndTimeMs("startPlayIconAttractAnimation", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
                com.tencent.mm.sdk.platformtools.m2.j("AdAttitudeAttractView", "attract animation end, start play icon attract animation", null);
            }
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
            adAttitudeAttractView.i();
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView$1");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView$1");
    }
}
