package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j4 implements s65.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdSocialAttitudeView f272846a;

    public j4(AdSocialAttitudeView adSocialAttitudeView) {
        this.f272846a = adSocialAttitudeView;
    }

    @Override // s65.u1
    public void onFlush() {
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$4");
        AdSocialAttitudeView adSocialAttitudeView = this.f272846a;
        if (AdSocialAttitudeView.j(adSocialAttitudeView) == null || AdSocialAttitudeView.j(adSocialAttitudeView).getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.e(AdSocialAttitudeView.a(adSocialAttitudeView), "mCheerIv is null or not visible", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "mCheerIv need to be gone", null);
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            adSocialAttitudeView.v();
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView");
            AdSocialAttitudeView.j(adSocialAttitudeView).clearAnimation();
            AdSocialAttitudeView.j(adSocialAttitudeView).setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$4");
    }
}
