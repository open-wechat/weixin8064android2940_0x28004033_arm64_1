package c81;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.webview.WebViewTransHelper;

/* loaded from: classes6.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final v0 f20740a;

    public n(v0 webViewController) {
        kotlin.jvm.internal.o.g(webViewController, "webViewController");
        this.f20740a = webViewController;
    }

    @JavascriptInterface
    public final void getContentFromWebpage(String str) {
        WebViewTransHelper webViewTransHelper = this.f20740a.W1;
        if (webViewTransHelper == null) {
            kotlin.jvm.internal.o.o("transHelper");
            throw null;
        }
        if (str == null) {
            str = "";
        }
        webViewTransHelper.b(str);
    }
}
