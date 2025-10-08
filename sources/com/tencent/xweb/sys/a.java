package com.tencent.xweb.sys;

import android.util.Log;
import android.webkit.CookieManager;
import com.tencent.xweb.WebView;
import gg5.w3;

/* loaded from: classes6.dex */
public class a implements zf5.b {

    /* renamed from: a, reason: collision with root package name */
    public final CookieManager f204535a;

    public a() {
        w3.c("SysCookieManagerWrapper", "SysCookieManagerWrapper, Default.");
        try {
            this.f204535a = CookieManager.getInstance();
        } catch (Exception e16) {
            String stackTraceString = Log.getStackTraceString(e16);
            w3.g("SysCookieManagerWrapper", "Create sys cookie manager failed." + stackTraceString);
            dg5.g.a(4, stackTraceString, 3, gg5.f.b());
        }
    }

    @Override // zf5.b
    public String a(String str) {
        CookieManager cookieManager = this.f204535a;
        return cookieManager == null ? "" : cookieManager.getCookie(str);
    }

    @Override // zf5.b
    public void b(String str, String str2) {
        CookieManager cookieManager = this.f204535a;
        if (cookieManager == null) {
            return;
        }
        cookieManager.setCookie(str, str2);
    }

    @Override // zf5.b
    public void c() {
        CookieManager cookieManager = this.f204535a;
        if (cookieManager == null) {
            return;
        }
        cookieManager.removeSessionCookie();
    }

    @Override // zf5.b
    public void d(boolean z16) {
        CookieManager cookieManager = this.f204535a;
        if (cookieManager == null) {
            return;
        }
        cookieManager.setAcceptCookie(z16);
    }

    @Override // zf5.b
    public void e() {
        CookieManager cookieManager = this.f204535a;
        if (cookieManager == null) {
            return;
        }
        cookieManager.removeAllCookie();
    }

    @Override // zf5.b
    public void f(WebView webView, boolean z16) {
        CookieManager cookieManager = this.f204535a;
        if (cookieManager == null) {
            return;
        }
        if (webView == null || webView.getWebViewUI() == null || !(webView.getWebViewUI() instanceof android.webkit.WebView)) {
            w3.c("SysCookieManagerWrapper", "setAcceptThirdPartyCookies, webview kind not match");
        } else {
            cookieManager.setAcceptThirdPartyCookies((android.webkit.WebView) webView.getWebViewUI(), z16);
        }
    }

    @Override // zf5.b
    public void flush() {
        CookieManager cookieManager = this.f204535a;
        if (cookieManager == null) {
            return;
        }
        cookieManager.flush();
    }

    public a(CookieManager cookieManager) {
        this.f204535a = cookieManager;
    }
}
