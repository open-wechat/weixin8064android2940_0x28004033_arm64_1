package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x extends th5.a implements kotlinx.coroutines.q0 {
    public x(kotlinx.coroutines.p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$special$$inlined$CoroutineExceptionHandler$1");
        kotlinx.coroutines.q0 q0Var = y.f313923a;
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper");
        com.tencent.mm.sdk.platformtools.m2.e("AdCombineFollowHfScreenHelper", "error = ".concat(oh5.a.b(th6)), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$special$$inlined$CoroutineExceptionHandler$1");
    }
}
