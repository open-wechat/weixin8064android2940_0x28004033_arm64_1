package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public class k4 implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdSocialAttitudeView f272863d;

    public k4(AdSocialAttitudeView adSocialAttitudeView) {
        this.f272863d = adSocialAttitudeView;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$5");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$5");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$5");
        int i16 = AdSocialAttitudeView.f153652w1;
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        AdSocialAttitudeView adSocialAttitudeView = this.f272863d;
        adSocialAttitudeView.getClass();
        SnsMethodCalculate.markStartTimeMs("startListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        try {
            MMPAGView mMPAGView2 = adSocialAttitudeView.f153657g;
            if (mMPAGView2 != null && !adSocialAttitudeView.f153681x0) {
                adSocialAttitudeView.f153681x0 = true;
                mMPAGView2.b(adSocialAttitudeView.f153676u1);
                com.tencent.mm.sdk.platformtools.m2.j(adSocialAttitudeView.f153654d, "startListenFlushListener", null);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("startListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$5");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$5");
        AdSocialAttitudeView adSocialAttitudeView = this.f272863d;
        com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "pagViewListener onAnimationEnd", null);
        if (AdSocialAttitudeView.j(adSocialAttitudeView) != null) {
            AdSocialAttitudeView.j(adSocialAttitudeView).setVisibility(0);
        }
        if (AdSocialAttitudeView.k(adSocialAttitudeView) != null) {
            AdSocialAttitudeView.k(adSocialAttitudeView).setVisibility(8);
        }
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        adSocialAttitudeView.w();
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        adSocialAttitudeView.v();
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$5");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$5");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$5");
    }
}
