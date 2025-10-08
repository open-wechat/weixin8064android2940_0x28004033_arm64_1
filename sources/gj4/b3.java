package gj4;

import android.content.Context;
import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class b3 {

    /* renamed from: a, reason: collision with root package name */
    public m f247347a;

    @JavascriptInterface
    public final void getContentFromWebpage(String str) {
        m mVar = this.f247347a;
        if ((mVar != null ? mVar.r() : null) != null) {
            m mVar2 = this.f247347a;
            Context contextR = mVar2 != null ? mVar2.r() : null;
            kotlin.jvm.internal.o.d(contextR);
            Object obj = (Context) new WeakReference(contextR).get();
            if (obj instanceof com.tencent.mm.plugin.webview.core.v0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebTransApi", "getContentFromWebpage", null);
                com.tencent.mm.plugin.webview.core.v0 v0Var = (com.tencent.mm.plugin.webview.core.v0) obj;
                if (str == null) {
                    str = "";
                }
                WebViewUI webViewUI = (WebViewUI) v0Var;
                webViewUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "getTransText", null);
                webViewUI.f173777n2.f174072g.b(str);
            }
        }
    }
}
