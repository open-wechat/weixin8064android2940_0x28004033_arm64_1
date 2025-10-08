package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* loaded from: classes6.dex */
public class e0 extends com.tencent.mm.plugin.webview.stub.b {

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f155421e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f155422f;

    public e0(Context context, yb0.m2 m2Var) {
        this.f155421e = new WeakReference(context);
        this.f155422f = new WeakReference(m2Var);
    }

    public final boolean c(yb0.m2 m2Var, int i16, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        if (m2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "onCallback, webViewController==null", null);
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
            return true;
        }
        com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) m2Var;
        gj4.m mVarG0 = q0Var.g0();
        com.tencent.mm.plugin.webview.permission.v vVar = q0Var.Q;
        if (i16 == 1006) {
            ((rd5.t0) rd5.t0.f344539d).B(new d0(this, bundle, vVar, mVarG0));
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public boolean callback(int i16, Bundle bundle) {
        yb0.m2 m2Var;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        try {
            m2Var = (yb0.m2) this.f155422f.get();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "In callback method, it happens something unwanted!", null);
        }
        if (m2Var != null) {
            c(m2Var, i16, bundle);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "callback, controller==null", null);
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String eh() {
        yb0.m2 m2Var;
        SnsMethodCalculate.markStartTimeMs("getCommitUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        try {
            m2Var = (yb0.m2) this.f155422f.get();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "callback: getCommitUrl failed", null);
        }
        if (m2Var != null) {
            String str = ((com.tencent.mm.plugin.webview.core.q0) m2Var).E;
            SnsMethodCalculate.markEndTimeMs("getCommitUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
            return str;
        }
        com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "getCommitUrl, controller==null", null);
        SnsMethodCalculate.markEndTimeMs("getCommitUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        return "";
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public Bundle f1(int i16, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("invokeAsResult", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        Bundle bundle2 = new Bundle();
        Context context = (Context) this.f155421e.get();
        Objects.toString(context);
        if (i16 == 101 && context != null && bundle != null) {
            try {
                bundle.setClassLoader(context.getClassLoader());
                Bundle bundle3 = bundle.getBundle("open_ui_with_webview_ui_extras");
                String strK = com.tencent.mm.sdk.platformtools.c2.k(bundle, "open_ui_with_webview_ui_plugin_name");
                String strK2 = com.tencent.mm.sdk.platformtools.c2.k(bundle, "open_ui_with_webview_ui_plugin_entry");
                Intent intent = new Intent();
                if (bundle3 == null) {
                    bundle3 = new Bundle();
                }
                oq4.l.j(context, strK, strK2, intent.putExtras(bundle3), null);
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "In invokeAsResult method, it happens something unwanted!", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("invokeAsResult", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        return bundle2;
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        yb0.m2 m2Var;
        SnsMethodCalculate.markStartTimeMs("getCurrentUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        try {
            m2Var = (yb0.m2) this.f155422f.get();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "callback: getCurrentUrl failed", null);
        }
        if (m2Var != null) {
            String strA0 = ((com.tencent.mm.plugin.webview.core.q0) m2Var).a0();
            SnsMethodCalculate.markEndTimeMs("getCurrentUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
            return strA0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "getCurrentUrl, controller==null", null);
        SnsMethodCalculate.markEndTimeMs("getCurrentUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        return "";
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public boolean rh(String str, String str2, Bundle bundle, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onHandleEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        yb0.m2 m2Var = (yb0.m2) this.f155422f.get();
        if (m2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "onHandleEnd, controller==null", null);
            SnsMethodCalculate.markEndTimeMs("onHandleEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
            return false;
        }
        try {
            gj4.m mVarG0 = ((com.tencent.mm.plugin.webview.core.q0) m2Var).g0();
            ((rd5.t0) rd5.t0.f344539d).B(new c0(this, mVarG0, str, str2, bundle, z16));
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "In onHandleEnd method, it happens something unwanted!", null);
        }
        SnsMethodCalculate.markEndTimeMs("onHandleEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback");
        return false;
    }
}
