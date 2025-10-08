package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class y5 implements s65.v1 {

    /* renamed from: d */
    public final /* synthetic */ c6 f273119d;

    /* renamed from: e */
    public final /* synthetic */ cv3.d f273120e;

    public y5(c6 c6Var, cv3.d dVar) {
        this.f273119d = c6Var;
        this.f273120e = dVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
        com.tencent.mm.sdk.platformtools.m2.j(this.f273119d.j(), "pag cancel!", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
        c6 c6Var = this.f273119d;
        com.tencent.mm.sdk.platformtools.m2.j(c6Var.j(), "fullScreen pag end!", null);
        String str = c6Var.j() + "dialog_dismiss";
        try {
            this.f273120e.dismiss();
        } catch (Throwable th6) {
            pw3.p.c(str, th6);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$3");
    }
}
