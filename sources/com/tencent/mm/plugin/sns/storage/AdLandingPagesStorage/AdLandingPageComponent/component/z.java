package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class z extends com.tencent.mm.plugin.webview.core.d3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f156134b;

    public z(k0 k0Var) {
        this.f156134b = k0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() {
        k0 k0Var = this.f156134b;
        SnsMethodCalculate.markStartTimeMs("onBinded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$1");
        try {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            yb0.m2 m2Var = k0Var.f155569v;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = ((com.tencent.mm.plugin.webview.core.q0) m2Var).e0();
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            e0 e0Var = k0Var.A;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            yb0.m2 m2Var2 = k0Var.f155569v;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent");
            v0VarE0.Re(e0Var, ((com.tencent.mm.plugin.webview.core.q0) m2Var2).V());
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "bind webview callback failed", null);
        }
        SnsMethodCalculate.markEndTimeMs("onBinded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$1");
    }
}
