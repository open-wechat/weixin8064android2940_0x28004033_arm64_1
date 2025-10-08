package nj4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.webview.luggage.r1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class l extends r1 {
    public l(n nVar) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.r1, com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        m2.j(l.class.getSimpleName(), "onPageStarted", null);
        super.p(webView, str, bitmap);
    }
}
