package com.unionpay;

import android.app.Activity;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class b implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final WebView f204671d;

    /* renamed from: e, reason: collision with root package name */
    public final Activity f204672e;

    /* renamed from: h, reason: collision with root package name */
    public boolean f204675h = false;

    /* renamed from: f, reason: collision with root package name */
    public final Map f204673f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Map f204674g = new HashMap();

    public b(Activity activity, WebView webView, a0 a0Var) {
        this.f204672e = activity;
        this.f204671d = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        settings.setDomStorageEnabled(true);
        try {
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
        } catch (Throwable unused) {
        }
        this.f204671d.addJavascriptInterface(this, "_WebViewJavascriptBridge");
        this.f204671d.setWebViewClient(new z(this, (byte) 0));
        this.f204671d.setWebChromeClient(new w(this, (byte) 0));
    }

    @JavascriptInterface
    public void _handleMessageFromJs(String str, String str2, String str3, String str4, String str5) {
        if (str2 != null) {
            HashMap map = (HashMap) this.f204674g;
            ((y) ((b0) map.get(str2))).a(str3);
            map.remove(str2);
            return;
        }
        a0 a0Var = null;
        y yVar = str4 != null ? new y(this, str4) : null;
        if (str5 == null || (a0Var = (a0) ((HashMap) this.f204673f).get(str5)) != null) {
            try {
                this.f204672e.runOnUiThread(new v(this, a0Var, str, yVar));
            } catch (Exception e16) {
                e16.getMessage();
            }
        }
    }

    public void a(String str, a0 a0Var) {
        ((HashMap) this.f204673f).put(str, a0Var);
    }
}
