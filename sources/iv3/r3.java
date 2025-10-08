package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class r3 implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f272991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cv3.d f272992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f272993f;

    public r3(d4 d4Var, cv3.d dVar, kotlinx.coroutines.q qVar) {
        this.f272991d = d4Var;
        this.f272992e = dVar;
        this.f272993f = qVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
        com.tencent.mm.sdk.platformtools.m2.j(this.f272991d.j(), "pag cancel!", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
        d4 d4Var = this.f272991d;
        com.tencent.mm.sdk.platformtools.m2.j(d4Var.j(), "pag end!", null);
        this.f272992e.dismiss();
        try {
            kotlinx.coroutines.q qVar = this.f272993f;
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n(d4Var.j(), e16, "onAnimationEnd resume error!", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$4$1$1");
    }
}
