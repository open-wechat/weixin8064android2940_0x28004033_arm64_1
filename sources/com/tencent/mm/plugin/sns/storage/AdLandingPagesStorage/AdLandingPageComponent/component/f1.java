package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.ui.tools.widget.MMWebViewWithJsApi;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes4.dex */
public class f1 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$1");
        try {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            MMWebView mMWebView = v0.E;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            if (mMWebView == null) {
                com.tencent.mm.plugin.webview.ui.tools.widget.a2 a2Var = com.tencent.mm.plugin.webview.ui.tools.widget.z1.f177458a;
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                ((xb0.v2) a2Var).getClass();
                MMWebViewWithJsApi mMWebViewWithJsApiA = com.tencent.mm.plugin.webview.ui.tools.widget.o4.a(context);
                SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                v0.E = mMWebViewWithJsApiA;
                SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "error with " + th6.getMessage(), null);
        }
        StringBuilder sb6 = new StringBuilder("final sWebViewInstance= ");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        MMWebView mMWebView2 = v0.E;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        sb6.append(mMWebView2);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$1");
    }
}
