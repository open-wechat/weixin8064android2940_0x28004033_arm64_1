package qk4;

import com.tencent.mm.plugin.webview.core.n1;
import com.tencent.xweb.WebView;
import com.tencent.xweb.z0;

/* loaded from: classes6.dex */
public final class a extends n1 {
    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        z0 settings;
        if (webView == null || (settings = webView.getSettings()) == null) {
            return;
        }
        settings.x(0);
    }
}
