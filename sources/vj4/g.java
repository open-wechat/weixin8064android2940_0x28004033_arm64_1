package vj4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;

/* loaded from: classes4.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebView f383500d;

    /* renamed from: e */
    public final /* synthetic */ m f383501e;

    /* renamed from: f */
    public final /* synthetic */ String f383502f;

    /* renamed from: g */
    public final /* synthetic */ int f383503g;

    /* renamed from: h */
    public final /* synthetic */ int f383504h;

    /* renamed from: i */
    public final /* synthetic */ String f383505i;

    /* renamed from: m */
    public final /* synthetic */ int f383506m;

    public g(WebView webView, m mVar, String str, int i16, int i17, String str2, int i18) {
        this.f383500d = webView;
        this.f383501e = mVar;
        this.f383502f = str;
        this.f383503g = i16;
        this.f383504h = i17;
        this.f383505i = str2;
        this.f383506m = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.f383500d;
        MMWebView mMWebView = webView instanceof MMWebView ? (MMWebView) webView : null;
        boolean z16 = false;
        if (mMWebView != null && mMWebView.f197979x) {
            z16 = true;
        }
        if (z16) {
            m2.j(this.f383501e.f383536a, "onPageFinished webview has destroyed", null);
        } else {
            g0.INSTANCE.idkeyStat(1653L, 33L, 1L, false);
            webView.evaluateJavascript("document.documentElement.innerHTML", new f(this.f383501e, this.f383502f, this.f383503g, this.f383504h, this.f383505i, this.f383506m));
        }
    }
}
