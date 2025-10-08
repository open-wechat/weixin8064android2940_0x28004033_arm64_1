package com.tencent.mm.plugin.sns.ad.widget.living;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* loaded from: classes4.dex */
public final class r extends th5.a implements q0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153973d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(p0 p0Var, AdLivingStreamContainer adLivingStreamContainer) {
        super(p0Var);
        this.f153973d = adLivingStreamContainer;
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$special$$inlined$CoroutineExceptionHandler$1");
        m2.e("MicroMsg.AdLivingStreamContainer", "error = ".concat(oh5.a.b(th6)), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i16 = AdLivingStreamContainer.f153837s1;
        SnsMethodCalculate.markStartTimeMs("access$setMHasError$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        AdLivingStreamContainer adLivingStreamContainer = this.f153973d;
        adLivingStreamContainer.K = true;
        SnsMethodCalculate.markEndTimeMs("access$setMHasError$p", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer");
        FrameLayout mPlayerContainer = adLivingStreamContainer.getMPlayerContainer();
        if (mPlayerContainer != null) {
            mPlayerContainer.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$special$$inlined$CoroutineExceptionHandler$1");
    }
}
