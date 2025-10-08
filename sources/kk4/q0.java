package kk4;

import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.plugin.webview.core.n1;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.xweb.WebView;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;

/* loaded from: classes6.dex */
public class q0 extends g3 {

    /* renamed from: b, reason: collision with root package name */
    public final o0 f291095b = new o0(this, null);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GameWebViewUI f291096c;

    public q0(GameWebViewUI gameWebViewUI, g0 g0Var) {
        this.f291096c = gameWebViewUI;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public n1 b() {
        return this.f291095b;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public d3 d() {
        return new p0(this, null);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public y0 f(WebView webView, x0 x0Var) {
        if (x0Var == null || x0Var.getUrl() == null) {
            return null;
        }
        return ((cm4.x) this.f291096c.f174724s3).i(webView, x0Var.getUrl().toString(), x0Var);
    }
}
