package nj4;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebResourceResponse;
import com.tencent.mm.plugin.webview.luggage.r1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import hx.g1;
import zc.n0;
import zc.o0;
import zc.p0;

/* loaded from: classes6.dex */
public class k extends r1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ we.a f311896b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f311897c;

    public k(n nVar, we.a aVar) {
        this.f311897c = nVar;
        this.f311896b = aVar;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.r1, com.tencent.xweb.h1
    public y0 A(WebView webView, String str) {
        m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "shouldInterceptRequest, url: %s", str);
        WebResourceResponse webResourceResponseC = ((n0) this.f311896b).c(str);
        y0 y0Var = webResourceResponseC != null ? new y0(webResourceResponseC.getMimeType(), webResourceResponseC.getEncoding(), webResourceResponseC.getStatusCode(), webResourceResponseC.getReasonPhrase(), webResourceResponseC.getResponseHeaders(), webResourceResponseC.getData()) : null;
        return y0Var != null ? y0Var : super.A(webView, str);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.r1, com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        g1 g1Var = (g1) bv4.n0.c(g1.class);
        String str2 = this.f311897c.H;
        ((gx.c) g1Var).getClass();
        if (com.tencent.mm.plugin.downloader.model.o.a(str, str2, webView)) {
            m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "use the downloader to download", null);
            return true;
        }
        ((n0) this.f311896b).a(str);
        return super.C(webView, str);
    }

    public final y0 D(x0 x0Var, Bundle bundle) {
        WebResourceResponse webResourceResponseB;
        z zVar = new z(x0Var.getUrl(), x0Var.isForMainFrame(), false, x0Var.hasGesture(), x0Var.getMethod(), x0Var.getRequestHeaders());
        n0 n0Var = (n0) this.f311896b;
        n0Var.getClass();
        n0Var.d(zVar.getUrl().toString());
        o0 o0Var = n0Var.f443423a;
        p0 p0Var = o0Var.f443428h;
        if (p0Var == null || (webResourceResponseB = p0Var.d(zVar, bundle)) == null) {
            webResourceResponseB = o0Var.f443432o.b(zVar.getUrl().toString());
        }
        if (webResourceResponseB != null) {
            return new y0(webResourceResponseB.getMimeType(), webResourceResponseB.getEncoding(), webResourceResponseB.getStatusCode(), webResourceResponseB.getReasonPhrase(), webResourceResponseB.getResponseHeaders(), webResourceResponseB.getData());
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.r1, com.tencent.xweb.h1
    public void m(WebView webView, String str) {
        this.f311896b.getClass();
        super.m(webView, str);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.r1, com.tencent.xweb.h1
    public void o(WebView webView, String str) throws Throwable {
        ((n0) this.f311896b).b(str);
        super.o(webView, str);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.r1, com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        o0 o0Var = ((n0) this.f311896b).f443423a;
        o0Var.f443436s = false;
        o0Var.f443434q = str;
        o0Var.f443430m.f380921d.getClass();
        p0 p0Var = o0Var.f443428h;
        if (p0Var != null) {
            p0Var.c(str);
        }
        super.p(webView, str, bitmap);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.r1, com.tencent.xweb.h1
    public y0 y(WebView webView, x0 x0Var) {
        m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "shouldInterceptRequest, url: %s", x0Var.getUrl().toString());
        y0 y0VarD = D(x0Var, new Bundle());
        return y0VarD != null ? y0VarD : super.y(webView, x0Var);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.r1, com.tencent.xweb.h1
    public y0 z(WebView webView, x0 x0Var, Bundle bundle) {
        m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "shouldInterceptRequest, url: %s", x0Var.getUrl().toString());
        y0 y0VarD = D(x0Var, bundle);
        return y0VarD != null ? y0VarD : super.A(webView, x0Var.getUrl().toString());
    }
}
