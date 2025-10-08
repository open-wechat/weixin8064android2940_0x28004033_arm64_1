package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class u5 extends th5.a implements kotlinx.coroutines.q0 {
    public u5(kotlinx.coroutines.p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$special$$inlined$CoroutineExceptionHandler$1");
        com.tencent.mm.sdk.platformtools.m2.e("AdSocialPatComponent", "error = ".concat(oh5.a.b(th6)), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        pw3.p.c("AdSocialPatComponent error", th6);
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$special$$inlined$CoroutineExceptionHandler$1");
    }
}
