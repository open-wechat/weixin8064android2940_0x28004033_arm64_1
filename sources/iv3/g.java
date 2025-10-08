package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public class g implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdAttitudePlayView f272801d;

    public g(AdAttitudePlayView adAttitudePlayView) {
        this.f272801d = adAttitudePlayView;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$1");
        com.tencent.mm.sdk.platformtools.m2.j("AdAttitudePlayView", "onAnimationCancel", null);
        AdAttitudePlayView adAttitudePlayView = this.f272801d;
        if (AdAttitudePlayView.b(adAttitudePlayView) != null) {
            ((AdSocialAttitudeView) AdAttitudePlayView.b(adAttitudePlayView)).s();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$1");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$1");
        com.tencent.mm.sdk.platformtools.m2.j("AdAttitudePlayView", "onAnimationStart", null);
        int i16 = AdAttitudePlayView.F;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        AdAttitudePlayView adAttitudePlayView = this.f272801d;
        adAttitudePlayView.f153638m = 2;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        if (AdAttitudePlayView.b(adAttitudePlayView) != null) {
            AdSocialAttitudeView adSocialAttitudeView = (AdSocialAttitudeView) AdAttitudePlayView.b(adAttitudePlayView);
            adSocialAttitudeView.getClass();
            SnsMethodCalculate.markStartTimeMs("onPAGAnimationExist", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            if (adSocialAttitudeView.f153661m != null) {
                com.tencent.mm.sdk.platformtools.m2.j(adSocialAttitudeView.f153654d, "warning: cheerContainer not enable", null);
                adSocialAttitudeView.f153661m.setEnabled(false);
            }
            SnsMethodCalculate.markEndTimeMs("onPAGAnimationExist", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$1");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$1");
        com.tencent.mm.sdk.platformtools.m2.j("AdAttitudePlayView", "onAnimationEnd", null);
        int i16 = AdAttitudePlayView.F;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        AdAttitudePlayView adAttitudePlayView = this.f272801d;
        adAttitudePlayView.f153638m = 3;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        MMPAGView mMPAGView2 = adAttitudePlayView.f153632d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView");
        mMPAGView2.setProgress(0.0d);
        adAttitudePlayView.setVisibility(8);
        if (AdAttitudePlayView.b(adAttitudePlayView) != null) {
            ((AdSocialAttitudeView) AdAttitudePlayView.b(adAttitudePlayView)).s();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$1");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$1");
        com.tencent.mm.sdk.platformtools.m2.j("AdAttitudePlayView", "onAnimationRepeat", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView$1");
    }
}
