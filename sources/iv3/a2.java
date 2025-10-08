package iv3;

import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;
import kotlin.Result;

/* loaded from: classes4.dex */
public final class a2 implements s65.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f272704a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f272705b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f272706c;

    public a2(d4 d4Var, kotlin.jvm.internal.h0 h0Var, kotlinx.coroutines.q qVar) {
        this.f272704a = d4Var;
        this.f272705b = h0Var;
        this.f272706c = qVar;
    }

    @Override // s65.u1
    public void onFlush() {
        MMPAGView cheerPAGView;
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1$1$1");
        d4 d4Var = this.f272704a;
        AdSocialAttitudeView adSocialAttitudeViewI = d4Var.I();
        if (adSocialAttitudeViewI != null && (cheerPAGView = adSocialAttitudeViewI.getCheerPAGView()) != null) {
            cheerPAGView.j((s65.u1) this.f272705b.f292782d);
        }
        try {
            kotlinx.coroutines.q qVar = this.f272706c;
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        } catch (IllegalStateException e16) {
            com.tencent.mm.sdk.platformtools.m2.n(d4Var.j(), e16, "resumeWith error", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$1$1$1");
    }
}
