package com.tencent.xweb.sys;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tencent.xweb.c1;
import com.tencent.xweb.f1;
import com.tencent.xweb.h1;
import com.tencent.xweb.n1;
import com.tencent.xweb.v0;
import com.tencent.xweb.y0;
import gg5.t0;
import gg5.w3;
import j61.y1;
import java.util.Locale;

/* loaded from: classes6.dex */
public class t extends WebViewClient {

    /* renamed from: a */
    public String f204563a = null;

    /* renamed from: b */
    public final /* synthetic */ v f204564b;

    public t(v vVar) {
        this.f204564b = vVar;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z16) {
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.l(vVar.f204567d, str, z16);
        } else {
            super.doUpdateVisitedHistory(webView, str, z16);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.m(vVar.f204567d, str);
        } else {
            super.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        w3.f("SysWebView", "onPageCommitVisible s = " + str);
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.n(vVar.f204567d, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        w3.f("SysWebView", "onPageFinished " + str);
        v vVar = this.f204564b;
        yf5.a aVar = vVar.f204575o;
        if (aVar != null) {
            aVar.g(false, vVar.f204567d.getFullscreenVideoKind() == c1.HOOK_EVALUTE_JS);
        }
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.o(vVar.f204567d, str);
        } else {
            super.onPageFinished(webView, str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - vVar.f204573m;
        t0.n(jCurrentTimeMillis);
        n1 n1Var = t0.f247072c;
        if (n1Var != null && jCurrentTimeMillis > 0 && jCurrentTimeMillis < 300000) {
            n1Var.a(y1.CTRL_INDEX, y1.CTRL_INDEX, 48, 49, 1, (int) jCurrentTimeMillis);
        }
        dg5.j.a(t0.c(str), null, 1, 0, (int) jCurrentTimeMillis, vVar.f204574n, str, f1.WV_KIND_SYS);
        vVar.f204573m = System.currentTimeMillis();
        vVar.f204567d.getDebugView().g();
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        w3.f("SysWebView", "onPageStarted " + str);
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.p(vVar.f204567d, str, bitmap);
        } else {
            super.onPageStarted(webView, str, bitmap);
        }
        String str2 = this.f204563a;
        if (str2 != null && str != null && !str.equals(str2) && t0.c(str) != t0.c(this.f204563a)) {
            if (t0.c(this.f204563a) == 1 && t0.c(str) == 2) {
                vVar.f204574n = 1;
            } else if (t0.c(this.f204563a) == 2 && t0.c(str) == 1) {
                vVar.f204574n = 2;
            }
        }
        this.f204563a = str;
        vVar.f204573m = System.currentTimeMillis();
        t0.m(str);
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 46L, 1L);
        }
        dg5.j.a(t0.c(str), null, 0, 0, 0, vVar.f204574n, str, f1.WV_KIND_SYS);
        yf5.a aVar = vVar.f204575o;
        if (aVar != null) {
            aVar.g(true, vVar.f204567d.getFullscreenVideoKind() == c1.HOOK_EVALUTE_JS);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i16, String str, String str2) {
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.q(vVar.f204567d, i16, str, str2);
        } else {
            super.onReceivedError(webView, i16, str, str2);
        }
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 1L, 1L);
        }
        n1 n1Var2 = t0.f247072c;
        if (n1Var2 != null) {
            n1Var2.b(577L, 47L, 1L);
        }
        dg5.j.a(t0.c(str2), null, 1, i16, (int) (System.currentTimeMillis() - vVar.f204573m), vVar.f204574n, str2, f1.WV_KIND_SYS);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        w3.f("SysWebView", "onReceivedHttpAuthRequest host:" + str + ", realm:" + str2);
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.s(vVar.f204567d, new f(httpAuthHandler), str, str2);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        w3.f("SysWebView", "onReceivedHttpError code:" + String.valueOf(webResourceResponse.getStatusCode()));
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.t(vVar.f204567d, new j(webResourceRequest), webResourceResponse == null ? null : new y0(webResourceResponse.getMimeType(), webResourceResponse.getEncoding(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceResponse.getResponseHeaders(), webResourceResponse.getData()));
        } else {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        w3.f("SysWebView", "onReceivedSslError " + sslError.getPrimaryError());
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.u(vVar.f204567d, new e(sslErrorHandler), sslError);
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f16, float f17) {
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            h1Var.w(vVar.f204567d, f16, f17);
        } else {
            super.onScaleChanged(webView, f16, f17);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        v vVar = this.f204564b;
        if (vVar.f204569f == null) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        j jVar = new j(webResourceRequest);
        v0 v0Var = jVar.f204553g;
        Bundle bundleA = v0Var == null ? null : v0Var.a();
        y0 y0VarZ = bundleA != null ? vVar.f204569f.z(vVar.f204567d, jVar, bundleA) : null;
        if (y0VarZ == null) {
            y0VarZ = vVar.f204569f.y(vVar.f204567d, jVar);
        }
        return k.a(y0VarZ);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        v vVar = this.f204564b;
        if (vVar.f204567d.getDebugView().i(str)) {
            return true;
        }
        w3.f("SysWebView", "shouldOverrideUrlLoading " + str);
        h1 h1Var = vVar.f204569f;
        if (h1Var == null) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        boolean zC = h1Var.C(vVar.f204567d, str);
        if (str == null || !str.toLowerCase(Locale.ROOT).startsWith("javascript")) {
            return zC;
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        w3.f("SysWebView", "shouldOverrideUrlLoading " + webResourceRequest.getUrl().toString());
        v vVar = this.f204564b;
        if (vVar.f204569f != null) {
            boolean zB = vVar.f204569f.B(vVar.f204567d, new j(webResourceRequest));
            Uri url = webResourceRequest.getUrl();
            String scheme = url != null ? url.getScheme() : "";
            if (scheme == null || !scheme.toLowerCase(Locale.ROOT).startsWith("javascript")) {
                return zB;
            }
            return false;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        v vVar = this.f204564b;
        h1 h1Var = vVar.f204569f;
        if (h1Var != null) {
            return k.a(h1Var.A(vVar.f204567d, str));
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        w3.f("SysWebView", "onReceivedError2");
        v vVar = this.f204564b;
        if (vVar.f204569f != null) {
            if (webResourceRequest.isForMainFrame() && webResourceError != null) {
                vVar.f204569f.q(vVar.f204567d, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
            }
            vVar.f204569f.r(vVar.f204567d, new j(webResourceRequest), webResourceError != null ? new d(webResourceError) : null);
        }
    }
}
