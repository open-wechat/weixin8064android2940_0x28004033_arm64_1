package xb0;

import com.tencent.mm.plugin.webview.util.WebViewControllerPreloadMrg;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b
/* loaded from: classes6.dex */
public final class h3 extends bv4.w implements yb0.x2 {
    public void aa() {
        WebViewControllerPreloadMrg.f177542a.b();
    }

    public void da(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        synchronized (WebViewControllerPreloadMrg.f177542a) {
            ConcurrentHashMap concurrentHashMap = WebViewControllerPreloadMrg.f177543b;
            com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) concurrentHashMap.get(url);
            if (q0Var == null) {
                return;
            }
            if (q0Var.L) {
                if (!q0Var.f171879J) {
                    q0Var.f171880a.destroy();
                    q0Var.D0();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewControllerPreloadMrg", "destroy ".concat(url), null);
                }
                WebViewControllerPreloadMrg.f177544c.remove(url);
                concurrentHashMap.remove(url);
            }
        }
    }
}
