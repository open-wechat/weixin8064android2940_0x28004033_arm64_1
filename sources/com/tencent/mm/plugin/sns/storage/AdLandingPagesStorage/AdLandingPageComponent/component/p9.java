package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p9 implements pw3.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x9 f155677a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f155678b;

    public p9(x9 x9Var, kotlin.jvm.internal.h0 h0Var) {
        this.f155677a = x9Var;
        this.f155678b = h0Var;
    }

    @Override // pw3.z
    public final void a(String str, boolean z16, String str2, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1$qrResultListener$1");
        ((rd5.t0) rd5.t0.f344539d).B(new o9(this.f155677a, this.f155678b));
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1$qrResultListener$1");
    }
}
