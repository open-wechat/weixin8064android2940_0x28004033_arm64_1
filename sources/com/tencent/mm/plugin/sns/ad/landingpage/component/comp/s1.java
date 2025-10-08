package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.MMProcessBar;

/* loaded from: classes4.dex */
public final class s1 implements com.tencent.mm.plugin.finder.webview.o0 {

    /* renamed from: a */
    public final /* synthetic */ g2 f153217a;

    public s1(g2 g2Var) {
        this.f153217a = g2Var;
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "--onError", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1970, 9);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void b(boolean z16, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("onCreateBoxWebViewEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "--onCreateBoxWebViewEnd, enablePreload=" + z16 + ", useCache=" + z18, null);
        SnsMethodCalculate.markEndTimeMs("onCreateBoxWebViewEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onInitWebViewStart", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "--onInitWebViewStart", null);
        SnsMethodCalculate.markEndTimeMs("onInitWebViewStart", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onInitWebViewEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "--onInitWebViewEnd", null);
        SnsMethodCalculate.markEndTimeMs("onInitWebViewEnd", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onCreateBoxWebViewStart", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "--onCreateBoxWebViewStart", null);
        SnsMethodCalculate.markEndTimeMs("onCreateBoxWebViewStart", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void f(int i16, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onExecuteActionCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "--onExecuteActionCode", null);
        SnsMethodCalculate.markEndTimeMs("onExecuteActionCode", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
    }

    @Override // com.tencent.mm.plugin.finder.webview.o0
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onWebViewReady", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "--onWebViewReady", null);
        SnsMethodCalculate.markStartTimeMs("access$getMWebLoadingView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        g2 g2Var = this.f153217a;
        MMProcessBar mMProcessBar = g2Var.K;
        SnsMethodCalculate.markEndTimeMs("access$getMWebLoadingView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (mMProcessBar != null) {
            mMProcessBar.setVisibility(4);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMWebLoadingView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        MMProcessBar mMProcessBar2 = g2Var.K;
        SnsMethodCalculate.markEndTimeMs("access$getMWebLoadingView$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (mMProcessBar2 != null) {
            mMProcessBar2.e();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1970, 8);
        SnsMethodCalculate.markEndTimeMs("onWebViewReady", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$doCustomLayout$3");
    }
}
