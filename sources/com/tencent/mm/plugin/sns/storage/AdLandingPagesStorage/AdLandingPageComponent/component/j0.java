package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.xweb.WebView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class j0 extends com.tencent.xweb.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final Reference f155539a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.permission.v f155540b;

    /* renamed from: c, reason: collision with root package name */
    public final f0 f155541c;

    public j0(Activity activity, com.tencent.mm.plugin.webview.permission.v vVar, f0 f0Var) {
        this.f155539a = new WeakReference(activity);
        this.f155540b = vVar;
        this.f155541c = f0Var;
    }

    @Override // com.tencent.xweb.s0
    public void g(String str, GeolocationPermissions.Callback callback) {
        Activity activity;
        SnsMethodCalculate.markStartTimeMs("onGeolocationPermissionsShowPrompt", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "onGeolocationPermissionsShowPrompt, origin = %s", str);
        try {
            activity = (Activity) this.f155539a.get();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.s("AdLandingFloatWebView", "the application has no geo permission.", null);
        }
        if (k0.Q(activity) && callback != null) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (pp4.u.d(activity, "android.permission.ACCESS_FINE_LOCATION", true)) {
                tw4.e1.J(activity, false, activity.getString(R.string.f49399l64, str), activity.getString(R.string.f49400l65), activity.getString(R.string.f46478x1), activity.getString(R.string.f46319sg), new h0(this, callback, str, activity), new i0(this, callback, str, activity));
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("AdLandingFloatWebView", "the application has no geo permission.", null);
            }
            SnsMethodCalculate.markEndTimeMs("onGeolocationPermissionsShowPrompt", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("AdLandingFloatWebView", "the activity is finished.", null);
        SnsMethodCalculate.markEndTimeMs("onGeolocationPermissionsShowPrompt", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
    }

    @Override // com.tencent.xweb.s0
    public boolean i(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onJsAlert", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
        SnsMethodCalculate.markEndTimeMs("onJsAlert", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean j(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        SnsMethodCalculate.markStartTimeMs("onJsConfirm", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
        SnsMethodCalculate.markEndTimeMs("onJsConfirm", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
        return false;
    }

    @Override // com.tencent.xweb.s0
    public void n(WebView webView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
        SnsMethodCalculate.markEndTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
    }

    @Override // com.tencent.xweb.s0
    public boolean q(WebView webView, ValueCallback valueCallback, com.tencent.xweb.r0 r0Var) {
        SnsMethodCalculate.markStartTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
        try {
            Activity activity = (Activity) this.f155539a.get();
            if ((k0.Q(activity) && r0Var.c() == 0) || r0Var.c() == 1) {
                if (r0Var.b() != null && r0Var.b().length > 0) {
                    String str = r0Var.b()[0];
                    String str2 = "*";
                    if (r0Var.d()) {
                        if ("image/*".equalsIgnoreCase(str)) {
                            str2 = "camera";
                        } else if ("video/*".equalsIgnoreCase(str)) {
                            str2 = "camcorder";
                        }
                    }
                    this.f155541c.a(activity, this.f155540b, null, valueCallback, str, str2);
                    SnsMethodCalculate.markEndTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatWebView", "onShowFileChooser, mode = MODE_OPEN, but params.getAcceptTypes is null", null);
                SnsMethodCalculate.markEndTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
                return true;
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "onShowFileChooser has something wrong", null);
        }
        SnsMethodCalculate.markEndTimeMs("onShowFileChooser", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$XWebChromeClient");
        return false;
    }
}
