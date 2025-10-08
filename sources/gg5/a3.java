package gg5;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class a3 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String queryParameter = uri.getQueryParameter("set_dark_mode");
        if (TextUtils.isEmpty(queryParameter)) {
            w3.g("XWebCommandHandler", "handleCommand, set dark mode error, config:" + queryParameter);
            return wf5.a.a();
        }
        WebView webView = lVar != null ? lVar.getWebView() : null;
        boolean z16 = false;
        if (webView == null) {
            w3.g("XWebCommandHandler", "setDarkMode, no webview");
        } else {
            w3.f("XWebCommandHandler", "setDarkMode, config:" + queryParameter);
            if (TextUtils.equals(queryParameter, "1")) {
                webView.getSettings().B(2);
                webView.getSettings().A(2);
            } else if (TextUtils.equals(queryParameter, "2")) {
                webView.getSettings().B(2);
                webView.getSettings().A(1);
            } else if (TextUtils.equals(queryParameter, "3")) {
                webView.getSettings().B(0);
            } else if (!TextUtils.equals(queryParameter, "4")) {
                w3.g("XWebCommandHandler", "setDarkMode, config error:" + queryParameter);
            }
            z16 = true;
        }
        return !z16 ? wf5.a.a() : wf5.a.b();
    }
}
