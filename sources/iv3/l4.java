package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes4.dex */
public class l4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdSocialAttitudeView f272872d;

    public l4(AdSocialAttitudeView adSocialAttitudeView) {
        this.f272872d = adSocialAttitudeView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$6");
        AdSocialAttitudeView adSocialAttitudeView = this.f272872d;
        com.tencent.mm.sdk.platformtools.m2.j(AdSocialAttitudeView.a(adSocialAttitudeView), "mCheerPAGView play posted", null);
        try {
            AdSocialAttitudeView.k(adSocialAttitudeView).g();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(AdSocialAttitudeView.a(adSocialAttitudeView), th6, "mCheerPAGView.play error", new Object[0]);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER);
            pw3.p.c("mCheerPAGView.play error", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView$6");
    }
}
