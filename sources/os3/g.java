package os3;

import android.net.Uri;
import android.net.http.SslError;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.g1;
import com.tencent.xweb.l0;
import com.tencent.xweb.w0;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import gl.d4;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class g extends n1 implements g1 {

    /* renamed from: a, reason: collision with root package name */
    public final h f322138a;

    public g(h webViewData) {
        kotlin.jvm.internal.o.g(webViewData, "webViewData");
        this.f322138a = webViewData;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) {
        h hVar = this.f322138a;
        SnsMethodCalculate.markStartTimeMs("onPageFinished", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        m2.j("SnsAd.WebViewClientListener", "onPageFinished, url is " + str, null);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(d4.COL_ID, hVar.c());
            jSONObject.put("componentId", hVar.b());
            jSONObject.put("url", str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("event", "onWebViewLoadFinish");
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            linkedHashMap.put("params", string);
            hVar.e(linkedHashMap);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onPageFinished", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) throws JSONException {
        h hVar = this.f322138a;
        SnsMethodCalculate.markStartTimeMs("onScrollChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        boolean z16 = true;
        char c16 = (i19 != 0 || i17 <= 0) ? (i19 <= 0 || i17 != 0) ? (char) 0 : (char) 2 : (char) 1;
        if (c16 > 0) {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("event", "onWebViewScrolled");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(d4.COL_ID, hVar.c());
                jSONObject.put("componentId", hVar.b());
                if (c16 != 1) {
                    z16 = false;
                }
                jSONObject.put("scrolled", z16);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                linkedHashMap.put("params", string);
                hVar.e(linkedHashMap);
            } catch (JSONException e16) {
                m2.j("SnsAd.WebViewClientListener", "the event error: " + e16.getMessage(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onScrollChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
        SnsMethodCalculate.markStartTimeMs("onOverScrolled", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        SnsMethodCalculate.markEndTimeMs("onOverScrolled", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        SnsMethodCalculate.markStartTimeMs("overScrollBy", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        SnsMethodCalculate.markEndTimeMs("overScrollBy", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        return false;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
        SnsMethodCalculate.markStartTimeMs("onContentHeightChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        SnsMethodCalculate.markEndTimeMs("onContentHeightChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        h hVar = this.f322138a;
        SnsMethodCalculate.markStartTimeMs("onPageStarted", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        m2.j("SnsAd.WebViewClientListener", "onPageStarted, url is " + str, null);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(d4.COL_ID, hVar.c());
            jSONObject.put("componentId", hVar.b());
            jSONObject.put("url", str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("event", "onWebViewLoadStart");
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            linkedHashMap.put("params", string);
            hVar.e(linkedHashMap);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onPageStarted", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void i(WebView webView, int i16, String str, String str2) {
        h hVar = this.f322138a;
        SnsMethodCalculate.markStartTimeMs("onReceivedError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        m2.j("SnsAd.WebViewClientListener", "onReceivedError, url is " + str2, null);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(d4.COL_ID, hVar.c());
            jSONObject.put("componentId", hVar.b());
            jSONObject.put("url", str2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("event", "onWebViewLoadError");
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            linkedHashMap.put("params", string);
            hVar.e(linkedHashMap);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onReceivedError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void j(WebView webView, x0 x0Var, w0 w0Var) {
        Uri url;
        SnsMethodCalculate.markStartTimeMs("onReceivedError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        StringBuilder sb6 = new StringBuilder("onReceivedError, url is ");
        String string = null;
        sb6.append(x0Var != null ? x0Var.getUrl() : null);
        m2.j("SnsAd.WebViewClientListener", sb6.toString(), null);
        if (x0Var != null && (url = x0Var.getUrl()) != null) {
            string = url.toString();
        }
        m(string);
        SnsMethodCalculate.markEndTimeMs("onReceivedError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void k(WebView webView, x0 x0Var, y0 y0Var) {
        Uri url;
        SnsMethodCalculate.markStartTimeMs("onReceivedHttpError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        StringBuilder sb6 = new StringBuilder("onReceivedHttpError, url is ");
        String string = null;
        sb6.append(x0Var != null ? x0Var.getUrl() : null);
        m2.j("SnsAd.WebViewClientListener", sb6.toString(), null);
        if (x0Var != null && (url = x0Var.getUrl()) != null) {
            string = url.toString();
        }
        m(string);
        SnsMethodCalculate.markEndTimeMs("onReceivedHttpError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void l(WebView webView, l0 l0Var, SslError sslError) {
        SnsMethodCalculate.markStartTimeMs("onReceivedSslError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        StringBuilder sb6 = new StringBuilder("onReceivedSslError, url is ");
        sb6.append(webView != null ? webView.getUrl() : null);
        m2.j("SnsAd.WebViewClientListener", sb6.toString(), null);
        m(webView != null ? webView.getUrl() : null);
        SnsMethodCalculate.markEndTimeMs("onReceivedSslError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }

    public final void m(String str) {
        Object objM311constructorimpl;
        f0 f0Var;
        h hVar = this.f322138a;
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (str != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(d4.COL_ID, hVar.c());
                jSONObject.put("componentId", hVar.b());
                jSONObject.put("url", str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("event", "onWebViewLoadError");
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                linkedHashMap.put("params", string);
                hVar.e(linkedHashMap);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("SnsAd.WebViewClientListener", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.WebViewClientListener");
    }
}
