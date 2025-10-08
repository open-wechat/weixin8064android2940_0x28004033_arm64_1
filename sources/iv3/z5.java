package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f273131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c6 f273132e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(long j16, c6 c6Var) {
        super(0);
        this.f273131d = j16;
        this.f273132e = c6Var;
    }

    @Override // di5.a
    public Object invoke() {
        float f16;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$4");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$4");
        long jAbs = Math.abs(System.currentTimeMillis() - this.f273131d);
        c6 c6Var = this.f273132e;
        com.tencent.mm.sdk.platformtools.m2.j(c6Var.j(), "onBackPressListener click! timeInterval is " + jAbs, null);
        float f17 = (float) jAbs;
        zx3.a aVarY = c6.y(c6Var);
        if (aVarY != null) {
            SnsMethodCalculate.markStartTimeMs("getFullScreenCanCloseDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.AdPatInfo");
            f16 = aVarY.f447901f;
            SnsMethodCalculate.markEndTimeMs("getFullScreenCanCloseDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.AdPatInfo");
        } else {
            f16 = 0.0f;
        }
        Boolean boolValueOf = Boolean.valueOf(!(f17 > f16));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$4");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$startFullScreenPag$4");
        return boolValueOf;
    }
}
