package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c6 f273027d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(c6 c6Var) {
        super(1);
        this.f273027d = c6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$2");
        com.tencent.mm.sdk.platformtools.m2.j(this.f273027d.j(), "doFullScreenVibrateDelay, mVibrateJob cancel " + ((Throwable) obj), null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$doFullScreenVibrateDelay$2");
        return f0Var;
    }
}
