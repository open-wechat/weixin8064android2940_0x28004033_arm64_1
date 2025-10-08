package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f155396d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f155397e;

    /* renamed from: f */
    public final /* synthetic */ yb0.r2 f155398f;

    public d0(e0 e0Var, Bundle bundle, com.tencent.mm.plugin.webview.permission.v vVar, yb0.r2 r2Var) {
        this.f155396d = bundle;
        this.f155397e = vVar;
        this.f155398f = r2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = this.f155396d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback$2");
        try {
            boolean zContainsKey = bundle.containsKey("jsapi_preverify_fun_list");
            com.tencent.mm.plugin.webview.permission.v vVar = this.f155397e;
            if (!zContainsKey || vVar == null) {
                boolean z16 = true;
                Object[] objArr = new Object[1];
                if (vVar == null) {
                    z16 = false;
                }
                objArr[0] = Boolean.valueOf(z16);
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "has JSAPI_CONTROL_BYTES wvPerm %b", objArr);
            } else {
                vVar.i(bundle);
            }
            ((gj4.m) this.f155398f).p();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "In onCallback method, it happens something unwanted!", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback$2");
    }
}
