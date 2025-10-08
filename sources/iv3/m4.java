package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdSocialAttitudeView f272894d;

    public m4(AdSocialAttitudeView adSocialAttitudeView) {
        this.f272894d = adSocialAttitudeView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$7");
        AdSocialAttitudeView adSocialAttitudeView = this.f272894d;
        com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "mCheerPAGView stop posted", null);
        AdSocialAttitudeView.k(adSocialAttitudeView).n();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$7");
    }
}
