package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l2 extends th5.a implements kotlinx.coroutines.q0 {
    public l2(kotlinx.coroutines.p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$special$$inlined$CoroutineExceptionHandler$1");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        com.tencent.mm.sdk.platformtools.m2.e("AdLandingHfScreenCombineFollowComp", "error = ".concat(oh5.a.b(th6)), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$special$$inlined$CoroutineExceptionHandler$1");
    }
}
