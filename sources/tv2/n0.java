package tv2;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.plugin.webview.model.d4;
import com.tencent.mm.plugin.webview.model.g4;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yt2.l f367261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f367262e;

    public n0(u0 u0Var, yt2.l lVar) {
        this.f367262e = u0Var;
        this.f367261d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2 = u0.f367280k + "thumb_" + System.currentTimeMillis() + ResourcesUtils.JPG;
        String str3 = this.f367261d.f439445i;
        u0 u0Var = this.f367262e;
        u0Var.getClass();
        WebViewJSSDKVideoItem webViewJSSDKVideoItemC = sv2.d.c(str3);
        if (webViewJSSDKVideoItemC == null) {
            webViewJSSDKVideoItemC = null;
        } else {
            WebViewJSSDKFileItem webViewJSSDKFileItemB = g4.f172862b.b(sv2.d.b(str2, str3));
            if (webViewJSSDKFileItemB != null) {
                webViewJSSDKVideoItemC.f172705f = webViewJSSDKFileItemB.f172706g;
            }
        }
        if (webViewJSSDKVideoItemC == null || (str = webViewJSSDKVideoItemC.f172704e) == null) {
            return;
        }
        u0Var.f367284d = str;
        d4 d4VarIa = com.tencent.mm.plugin.webview.modeltools.z.Ia();
        com.tencent.mm.plugin.webview.model.n0 n0Var = u0Var.f367289i;
        CopyOnWriteArraySet copyOnWriteArraySet = d4VarIa.f172795d;
        if (copyOnWriteArraySet != null && n0Var != null && !copyOnWriteArraySet.contains(n0Var)) {
            copyOnWriteArraySet.add(n0Var);
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().b(u0Var.f367290j);
        x3.h(new o0(u0Var, webViewJSSDKVideoItemC));
    }
}
