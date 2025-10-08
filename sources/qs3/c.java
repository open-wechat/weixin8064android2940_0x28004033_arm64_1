package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* loaded from: classes4.dex */
public final class c extends th5.a implements q0 {
    public c(p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$$inlined$CoroutineExceptionHandler$1");
        m2.e("SnsAd.LandPageLauncher", "the exception is " + th6.getMessage(), null);
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$$inlined$CoroutineExceptionHandler$1");
    }
}
