package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f272973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f272974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zx3.p f272975f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(d4 d4Var, long j16, zx3.p pVar) {
        super(0);
        this.f272973d = d4Var;
        this.f272974e = j16;
        this.f272975f = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$3");
        com.tencent.mm.sdk.platformtools.m2.j(this.f272973d.j(), "onBackPressListener click!", null);
        long jAbs = Math.abs(System.currentTimeMillis() - this.f272974e);
        zx3.p pVar = this.f272975f;
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getFullScreenCanCloseDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        float f16 = pVar.f447995o;
        SnsMethodCalculate.markEndTimeMs("getFullScreenCanCloseDelayTime", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        Boolean boolValueOf = Boolean.valueOf(!(jAbs > ((long) ((int) f16))));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startFullScreenPag$3");
        return boolValueOf;
    }
}
