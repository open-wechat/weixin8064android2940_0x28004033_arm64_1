package bg5;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.tencent.mapsdk.internal.rv;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.xweb.c1;
import com.tencent.xweb.f1;
import com.tencent.xweb.h1;
import com.tencent.xweb.n1;
import com.tencent.xweb.pinus.sdk.WebView;
import com.tencent.xweb.pinus.sdk.WebViewClient;
import com.tencent.xweb.v0;
import com.tencent.xweb.y0;
import gg5.s3;
import gg5.t0;
import gg5.w3;
import j61.y1;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class d0 extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public String f15742a = null;

    /* renamed from: b, reason: collision with root package name */
    public String f15743b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f15744c = null;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f15745d;

    public d0(i0 i0Var) {
        this.f15745d = i0Var;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z16) {
        if (str != null && str.startsWith("data:text/html;charset=utf-8")) {
            w3.g("PinusWebView", "doUpdateVisitedHistory, ignore");
            return;
        }
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.l(i0Var.f15762d, str, z16);
        } else {
            super.doUpdateVisitedHistory(webView, str, z16);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.m(i0Var.f15762d, str);
        } else {
            super.onLoadResource(webView, str);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        w3.f("PinusWebView", "onPageCommitVisible, webview:" + webView.hashCode() + ", url:" + str);
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.n(i0Var.f15762d, str);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        String str2 = this.f15743b;
        if (str2 != null && str2.equals(str)) {
            w3.f("PinusWebView", "onPageFinished abandoned, url:" + str);
            return;
        }
        w3.f("PinusWebView", "onPageFinished, webview:" + webView.hashCode() + ", url:" + str);
        i0 i0Var = this.f15745d;
        yf5.a aVar = i0Var.f15776u;
        if (aVar != null) {
            aVar.g(false, i0Var.f15762d.getFullscreenVideoKind() == c1.HOOK_EVALUTE_JS);
        }
        this.f15743b = str;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.o(i0Var.f15762d, str);
        } else {
            super.onPageFinished(webView, str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - i0Var.f15770o;
        t0.n(jCurrentTimeMillis);
        n1 n1Var = t0.f247072c;
        if (n1Var != null && jCurrentTimeMillis > 0 && jCurrentTimeMillis < 300000) {
            n1Var.a(y1.CTRL_INDEX, y1.CTRL_INDEX, 6, 7, 1, (int) jCurrentTimeMillis);
        }
        dg5.j.a(t0.c(str), this.f15744c, 1, 0, (int) jCurrentTimeMillis, i0Var.f15773r, str, f1.WV_KIND_PINUS);
        i0Var.f15770o = System.currentTimeMillis();
        i0Var.f15762d.getDebugView().g();
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        w3.f("PinusWebView", "onPageStarted, webview:" + webView.hashCode() + ", url:" + str);
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.p(i0Var.f15762d, str, bitmap);
        } else {
            super.onPageStarted(webView, str, bitmap);
        }
        this.f15743b = null;
        this.f15744c = t0.a();
        String str2 = this.f15742a;
        if (str2 != null && str != null && !str.equals(str2) && t0.c(str) != t0.c(this.f15742a)) {
            if (t0.c(this.f15742a) == 1 && t0.c(str) == 2) {
                i0Var.f15773r = 1;
            } else if (t0.c(this.f15742a) == 2 && t0.c(str) == 1) {
                i0Var.f15773r = 2;
            }
        }
        this.f15742a = str;
        i0Var.f15770o = System.currentTimeMillis();
        t0.m(str);
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 4L, 1L);
        }
        dg5.j.a(t0.c(str), this.f15744c, 0, 0, 0, i0Var.f15773r, str, f1.WV_KIND_PINUS);
        yf5.a aVar = i0Var.f15776u;
        if (aVar != null) {
            aVar.g(true, i0Var.f15762d.getFullscreenVideoKind() == c1.HOOK_EVALUTE_JS);
        }
        i0Var.f15777v.getClass();
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onReceivedError(WebView webView, int i16, String str, String str2) throws Throwable {
        w3.f("PinusWebView", "onReceivedError, webview:" + webView.hashCode() + ", errorCode:" + i16 + ", desc:" + str + ", url:" + str2);
        i0 i0Var = this.f15745d;
        i0Var.f15771p = true;
        h1 h1Var = i0Var.f15766h;
        com.tencent.xweb.WebView webView2 = i0Var.f15762d;
        if (h1Var != null) {
            h1Var.q(webView2, i16, str, str2);
        } else {
            super.onReceivedError(webView, i16, str, str2);
        }
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 1L, 1L);
        }
        n1 n1Var2 = t0.f247072c;
        if (n1Var2 != null) {
            n1Var2.b(577L, 5L, 1L);
        }
        dg5.j.a(t0.c(str2), this.f15744c, 1, i16, (int) (System.currentTimeMillis() - i0Var.f15770o), i0Var.f15773r, str2, f1.WV_KIND_PINUS);
        h1 h1Var2 = i0Var.f15766h;
        if (h1Var2 == null || !h1Var2.x(webView2, i16, str, str2)) {
            i0Var.f15764f.loadDataWithBaseURL("file:///android_asset/", s3.a(webView2.getContext(), i16, str, str2), "text/html", ProtocolPackage.ServerEncoding, null);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, com.tencent.xweb.pinus.sdk.g gVar, String str, String str2) {
        w3.f("PinusWebView", "onReceivedHttpAuthRequest, host:" + str + ", realm:" + str2);
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.s(i0Var.f15762d, new p(gVar), str, str2);
        } else {
            super.onReceivedHttpAuthRequest(webView, gVar, str, str2);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        w3.f("PinusWebView", "onReceivedHttpError, webview:" + webView.hashCode() + ", errorCode:" + String.valueOf(webResourceResponse.getStatusCode()));
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.t(i0Var.f15762d, new t(webResourceRequest), webResourceResponse == null ? null : new y0(webResourceResponse.getMimeType(), webResourceResponse.getEncoding(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceResponse.getResponseHeaders(), webResourceResponse.getData()));
        } else {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
        if (webResourceRequest.isForMainFrame()) {
            onPageFinished(webView, webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : "");
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onReceivedSslError(WebView webView, com.tencent.xweb.pinus.sdk.q qVar, SslError sslError) {
        w3.f("PinusWebView", "onReceivedSslError, webview:" + webView.hashCode() + ", error:" + sslError.getPrimaryError());
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.u(i0Var.f15762d, new s(qVar), sslError);
        } else {
            super.onReceivedSslError(webView, qVar, sslError);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public boolean onRenderProcessGone(WebView webView, com.tencent.xweb.j0 j0Var) throws UnsupportedEncodingException {
        w3.f("PinusWebView", "onRenderProcessGone, webview:" + webView.hashCode() + ", didCrash:" + j0Var.a() + ", rendererPriorityAtExit:" + j0Var.b());
        boolean zA = j0Var.a();
        int iB = j0Var.b();
        String strEncode = "";
        int i16 = 0;
        try {
            String url = webView.getUrl();
            if (url != null) {
                strEncode = URLEncoder.encode(url, rv.f32703b);
            }
            Context context = webView.getContext();
            if (context instanceof MutableContextWrapper) {
                context = ((MutableContextWrapper) context).getBaseContext();
            }
            if (context != null) {
                i16 = context instanceof Activity ? 1 : 2;
            }
        } catch (Exception e16) {
            w3.d("KVReportForRenderProcessGone", "report, error", e16);
        }
        String str = i16 + "," + (zA ? 1 : 0) + "," + iB + "," + strEncode + ",20250904," + XWalkEnvironment.d();
        w3.f("KVReportForRenderProcessGone", "report:" + str);
        t0.t(26011, str);
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        return h1Var != null ? h1Var.v(i0Var.f15762d, new c0(this, j0Var)) : super.onRenderProcessGone(webView, j0Var);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onScaleChanged(WebView webView, float f16, float f17) {
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.w(i0Var.f15762d, f16, f17);
        } else {
            super.onScaleChanged(webView, f16, f17);
        }
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        i0 i0Var = this.f15745d;
        if (i0Var.f15766h == null) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        t tVar = new t(webResourceRequest);
        v0 v0Var = tVar.f15804g;
        Bundle bundleA = v0Var == null ? null : v0Var.a();
        y0 y0VarZ = bundleA != null ? i0Var.f15766h.z(i0Var.f15762d, tVar, bundleA) : null;
        if (y0VarZ == null) {
            y0VarZ = i0Var.f15766h.y(i0Var.f15762d, tVar);
        }
        if (y0VarZ == null) {
            y0VarZ = i0Var.f15766h.A(i0Var.f15762d, webResourceRequest.getUrl().toString());
        }
        return u.a(y0VarZ);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        i0 i0Var = this.f15745d;
        if (i0Var.f15762d.getDebugView().i(webResourceRequest.getUrl().toString())) {
            return true;
        }
        if (i0Var.f15766h == null) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        boolean zB = i0Var.f15766h.B(i0Var.f15762d, new t(webResourceRequest));
        w3.f("PinusWebView", "shouldOverrideUrlLoading, ret:" + zB + ", url:" + webResourceRequest.getUrl().toString());
        return zB;
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        i0 i0Var = this.f15745d;
        if (i0Var.f15762d.getDebugView().i(str)) {
            return true;
        }
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            boolean zC = h1Var.C(i0Var.f15762d, str);
            w3.f("PinusWebView", "shouldOverrideUrlLoading, ret:" + zC + ", url:" + str);
            return zC;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            return u.a(h1Var.A(i0Var.f15762d, str));
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // com.tencent.xweb.pinus.sdk.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, com.tencent.xweb.pinus.sdk.s sVar) {
        StringBuilder sb6 = new StringBuilder("onReceivedError, webview:");
        sb6.append(webView.hashCode());
        sb6.append(", errorCode:");
        com.tencent.xweb.pinus.sdk.t tVar = (com.tencent.xweb.pinus.sdk.t) sVar;
        sb6.append(tVar.b());
        sb6.append(", desc:");
        sb6.append((Object) tVar.a());
        sb6.append(", url:");
        sb6.append(webResourceRequest.getUrl());
        w3.f("PinusWebView", sb6.toString());
        i0 i0Var = this.f15745d;
        h1 h1Var = i0Var.f15766h;
        if (h1Var != null) {
            h1Var.r(i0Var.f15762d, new t(webResourceRequest), new n(tVar));
        } else {
            super.onReceivedError(webView, webResourceRequest, tVar);
        }
    }
}
