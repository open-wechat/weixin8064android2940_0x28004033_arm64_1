package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m3 extends th5.a implements kotlinx.coroutines.q0 {
    public m3(kotlinx.coroutines.p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$special$$inlined$CoroutineExceptionHandler$1");
        n3.f313769a.c();
        com.tencent.mm.sdk.platformtools.m2.e("AdQrClickHelper", "error = ".concat(oh5.a.b(th6)), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$special$$inlined$CoroutineExceptionHandler$1");
    }
}
