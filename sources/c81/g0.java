package c81;

import android.net.Uri;
import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.core.f3;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class g0 extends g3 {

    /* renamed from: b, reason: collision with root package name */
    public final d3 f20694b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f20695c;

    public g0(v0 v0Var) {
        this.f20695c = v0Var;
        this.f20694b = new f0(v0Var);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public d3 d() {
        return this.f20694b;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public com.tencent.xweb.y0 f(WebView webview, com.tencent.xweb.x0 request) {
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        v0 v0Var = this.f20695c;
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = v0Var.S1;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        if (oVar.k()) {
            com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar2 = v0Var.S1;
            if (oVar2 == null) {
                kotlin.jvm.internal.o.o("mView");
                throw null;
            }
            oVar2.t(v0Var.a0(), request);
        }
        Uri url = request.getUrl();
        kotlin.jvm.internal.o.f(url, "getUrl(...)");
        com.tencent.xweb.y0 y0VarD1 = v0Var.D1(url);
        if (y0VarD1 != null) {
            return y0VarD1;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean j(String url, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        return this.f20695c.f20802a2.c(url, z16, i16);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public f3 q(WebView webView, com.tencent.xweb.x0 request) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(request, "request");
        if (!request.isForMainFrame() || !v(request.getUrl())) {
            return super.q(webView, request);
        }
        String string = request.getUrl().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        v0 v0Var = this.f20695c;
        m2.j(v0Var.C1(), "overrideUrl for " + string + ", force sync geta8key because not in bizDomainList", null);
        v0Var.V0(string, true, 8);
        return new f3(true, true);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public f3 r(WebView webView, String url) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(url, "url");
        boolean zV = false;
        boolean z16 = url.length() == 0;
        v0 v0Var = this.f20695c;
        if (!z16) {
            try {
                zV = v(Uri.parse(url));
            } catch (Exception e16) {
                m2.e(v0Var.C1(), "check shouldInterceptAndGetA8KeySyncForNotInBizDomainList for url:" + url + " parse uri failed " + e16, null);
            }
        }
        if (!zV) {
            return super.r(webView, url);
        }
        m2.j(v0Var.C1(), "overrideUrl for " + url + ", force sync geta8key because not in bizDomainList", null);
        v0Var.V0(url, true, 8);
        return new f3(true, true);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean s(int i16, boolean z16, String reqUrl, String fullUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        if (this.f20695c.f20802a2.b(i16, z16, reqUrl, fullUrl)) {
            return true;
        }
        super.s(i16, z16, reqUrl, fullUrl);
        return false;
    }

    public final boolean v(Uri uri) {
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f20695c.S1;
        if (oVar == null) {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
        ArrayList bizDomainList = oVar.getBizDomainList();
        if (bizDomainList == null || bizDomainList.isEmpty()) {
            return false;
        }
        String host = uri != null ? uri.getHost() : null;
        return ((host == null || host.length() == 0) || bizDomainList.contains(host)) ? false : true;
    }
}
