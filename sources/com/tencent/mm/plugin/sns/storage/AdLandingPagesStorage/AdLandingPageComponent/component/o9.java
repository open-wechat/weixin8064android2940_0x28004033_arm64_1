package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x9 f155658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f155659e;

    public o9(x9 x9Var, kotlin.jvm.internal.h0 h0Var) {
        this.f155658d = x9Var;
        this.f155659e = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1$qrResultListener$1$1");
        x9.a(this.f155658d, (com.tencent.mm.ui.widget.dialog.r3) this.f155659e.f292782d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1$qrResultListener$1$1");
    }
}
