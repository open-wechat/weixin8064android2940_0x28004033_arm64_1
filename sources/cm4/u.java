package cm4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f25340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f25341e;

    public u(x xVar, WebView webView) {
        this.f25341e = xVar;
        this.f25340d = webView;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebView webView = this.f25340d;
        if (webView == null) {
            m2.j("MicroMsg.Wepkg.WePkgPlugin", "injectGameJs, webview == null", null);
            return;
        }
        x xVar = this.f25341e;
        String str = String.format("javascript:(function() {window.__usewepkg__=%s;})();", String.valueOf(xVar.d(xVar.f25345a)));
        m2.j("MicroMsg.Wepkg.WePkgPlugin", "__usewepkg__: %s", str);
        webView.evaluateJavascript(str, null);
        String str2 = String.format("javascript:(function() {window.__lowPowerMode__=%s;})();", String.valueOf(com.tencent.mm.plugin.game.commlib.util.c.a()));
        m2.j("MicroMsg.Wepkg.WePkgPlugin", "__lowPowerMode__: %s", str2);
        webView.evaluateJavascript(str2, null);
        String str3 = String.format("javascript:(function() {window.__lowPower__=%s;})();", String.valueOf(com.tencent.mm.plugin.game.commlib.util.c.f130995a));
        m2.j("MicroMsg.Wepkg.WePkgPlugin", "__lowPower__: %s", str3);
        webView.evaluateJavascript(str3, null);
        String str4 = String.format("javascript:(function() {window.__game_center_preload__=%s;})();", String.valueOf(xVar.f25364t));
        m2.j("MicroMsg.Wepkg.WePkgPlugin", "__game_center_preload__: %s", str4);
        webView.evaluateJavascript(str4, null);
        String str5 = String.format("javascript:(function() {window.__is_game_center_preload_page__=%s;})();", String.valueOf(xVar.f25364t));
        m2.j("MicroMsg.Wepkg.WePkgPlugin", "__is_game_center_preload_page__: %s", str5);
        webView.evaluateJavascript(str5, null);
    }
}
