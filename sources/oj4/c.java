package oj4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.core.f3;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.xweb.WebView;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes6.dex */
public final class c extends g3 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f320259b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f320260c;

    /* renamed from: d, reason: collision with root package name */
    public int f320261d;

    @Override // com.tencent.mm.plugin.webview.core.g3
    public y0 f(WebView webView, x0 request) {
        y0 y0Var;
        o.g(webView, "webView");
        o.g(request, "request");
        try {
            if (this.f320259b && this.f320260c) {
                c().i();
                String string = webView.getUrl().toString();
                String string2 = request.getUrl().toString();
                o.f(string2, "toString(...)");
                boolean zIsForMainFrame = request.isForMainFrame();
                String str = Thread.currentThread().getName() + '_' + Thread.currentThread().hashCode();
                if (zIsForMainFrame && string2.equals(string)) {
                    b bVar = b.f320257a;
                    if (bVar.d(string2) && !bVar.b(string2)) {
                        y0 y0VarA = a.f320256a.a(string2);
                        if (y0VarA != null) {
                            g0.INSTANCE.y(1951, 6);
                            m2.s("MicroMsg.WebViewHighRiskAdH5Interceptor", "intercept: ok      , thread=" + str + ", isMainFrame=" + zIsForMainFrame + ", controller=" + c().hashCode() + ", reqUrl=" + string2 + ", webUrl=" + string, null);
                            String str2 = z.f182616a;
                        } else {
                            m2.s("MicroMsg.WebViewHighRiskAdH5Interceptor", "intercept: default0, thread=" + str + ", isMainFrame=" + zIsForMainFrame + ", controller=" + c().hashCode() + ", reqUrl=" + string2 + ", webUrl=" + string, null);
                        }
                        return y0VarA;
                    }
                }
                c().hashCode();
            }
            y0Var = null;
        } catch (Throwable th6) {
            y0Var = null;
            m2.e("MicroMsg.WebViewHighRiskAdH5Interceptor", "intercept, exp=" + th6, null);
        }
        super.f(webView, request);
        return y0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean g(WebView webview, int i16, String description, String failingUrl) {
        o.g(webview, "webview");
        o.g(description, "description");
        o.g(failingUrl, "failingUrl");
        try {
            if (this.f320259b && this.f320260c) {
                m2.e("MicroMsg.WebViewHighRiskAdH5Interceptor", "interceptLoadError: errorCode" + i16 + ", description" + description + ", failingUrl" + failingUrl, null);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebViewHighRiskAdH5Interceptor", "interceptLoadError, exp=" + th6, null);
        }
        super.g(webview, i16, description, failingUrl);
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public void h() {
        b bVar = b.f320257a;
        this.f320259b = bVar.c();
        this.f320261d = 0;
        String strI = c().i();
        this.f320260c = (strI == null || strI.length() == 0 ? false : n0.A(strI, "adCgiRedirect=1", false, 2, null)) || bVar.d(strI);
        m2.j("MicroMsg.WebViewHighRiskAdH5Interceptor", "onAttachController,  isExptEnabled=" + this.f320259b + ", hasFlag=" + this.f320260c + ", this.hash=" + hashCode() + ", controller.hash=" + c().hashCode() + ", thread=" + (Thread.currentThread().getName() + '_' + Thread.currentThread().hashCode()) + ", rawUrl=" + strI, null);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public f3 q(WebView webView, x0 request) {
        o.g(webView, "webView");
        o.g(request, "request");
        try {
            if (this.f320259b && this.f320260c) {
                String strI = c().i();
                String string = webView.getUrl().toString();
                String string2 = request.getUrl().toString();
                o.f(string2, "toString(...)");
                String str = Thread.currentThread().getName() + '_' + Thread.currentThread().hashCode();
                b bVar = b.f320257a;
                if (bVar.d(string2) && !bVar.b(string2)) {
                    webView.loadUrl(string2);
                    m2.j("MicroMsg.WebViewHighRiskAdH5Interceptor", "--overrideUrl : ok , thread=" + str + ", isForMainFrame=" + request.isForMainFrame() + ", reqUrl=" + string2 + ", webUrl=" + string, null);
                    return new f3(true, true);
                }
                m2.j("MicroMsg.WebViewHighRiskAdH5Interceptor", "--overrideUrl : default, thread=" + str + ", isForMainFrame=" + request.isForMainFrame() + ", reqUrl=" + string2 + ", webUrl=" + string, null);
                int i16 = this.f320261d + 1;
                this.f320261d = i16;
                if (i16 == 2) {
                    g0.INSTANCE.c(19789, "ad_h5_multi_override", "", 0, 0, strI);
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebViewHighRiskAdH5Interceptor", "overrideUrl, exp=" + th6, null);
        }
        return super.q(webView, request);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public f3 r(WebView webView, String url) {
        o.g(webView, "webView");
        o.g(url, "url");
        try {
            if (this.f320259b && this.f320260c) {
                c().i();
                String string = webView.getUrl().toString();
                String str = Thread.currentThread().getName() + '_' + Thread.currentThread().hashCode();
                b bVar = b.f320257a;
                if (bVar.d(url) && !bVar.b(url)) {
                    webView.loadUrl(url);
                    m2.j("MicroMsg.WebViewHighRiskAdH5Interceptor", "--overrideUrl2: ok , thread=" + str + ", reqUrl=" + url + ", webUrl=" + string, null);
                    return new f3(true, true);
                }
                m2.j("MicroMsg.WebViewHighRiskAdH5Interceptor", "--overrideUrl2: default, thread=" + str + ", reqUrl=" + url + ", webUrl=" + string, null);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebViewHighRiskAdH5Interceptor", "overrideUrl2, exp=" + th6, null);
        }
        return super.r(webView, url);
    }
}
