package ne1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.h1;
import com.tencent.xweb.w0;
import com.tencent.xweb.x0;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class g extends h1 {

    /* renamed from: a */
    public final /* synthetic */ h f310721a;

    public g(h hVar) {
        this.f310721a = hVar;
    }

    @Override // com.tencent.xweb.h1
    public void n(WebView webView, String str) {
        m2.j("Luggage.RichTextWebView", "onPageCommitVisible", null);
        o.d(webView);
        h.a(this.f310721a, webView);
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        m2.j("Luggage.RichTextWebView", "onPageFinished", null);
        o.d(webView);
        h.a(this.f310721a, webView);
    }

    @Override // com.tencent.xweb.h1
    public void q(WebView webView, int i16, String description, String str) {
        o.g(description, "description");
        m2.e("Luggage.RichTextWebView", "onReceivedError errorCode:" + i16 + " Error: " + description, null);
    }

    @Override // com.tencent.xweb.h1
    public void r(WebView webView, x0 x0Var, w0 error) {
        o.g(error, "error");
        m2.e("Luggage.RichTextWebView", "onReceivedError Error: %s", error.a());
    }
}
