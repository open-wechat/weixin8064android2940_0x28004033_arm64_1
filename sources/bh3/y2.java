package bh3;

import android.webkit.WebSettings;
import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class y2 extends com.tencent.xweb.h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MailWebViewUI f16159a;

    public y2(MailWebViewUI mailWebViewUI) {
        this.f16159a = mailWebViewUI;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        if (str.startsWith("weixin://private/getcontentwidth/")) {
            MailWebViewUI.K6(this.f16159a, str);
            return true;
        }
        webView.loadUrl(str);
        return true;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        ((xb0.f4) ((yb0.l3) bv4.n0.c(yb0.l3.class))).getClass();
        z8.i(webView, "weixin://private/getcontentwidth/", "document.getElementsByTagName('html')[0].scrollWidth;", true);
    }

    @Override // com.tencent.xweb.h1
    public void w(WebView webView, float f16, float f17) {
        this.f16159a.f145695e.getSettings().F(WebSettings.LayoutAlgorithm.NORMAL);
    }
}
