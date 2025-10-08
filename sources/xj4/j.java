package xj4;

import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.n2;
import com.tencent.mm.plugin.webview.model.h2;
import com.tencent.mm.plugin.webview.model.w5;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f424317d;

    public j(o oVar) {
        this.f424317d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c3 c3Var;
        h2 h2Var;
        o oVar = this.f424317d;
        if (!oVar.f424341s.f424320b) {
            m2.s("MicroMsg.WebViewSnapshotHelper", "show progressBar on time expire", null);
            oVar.f424341s.n();
            w5.k(18L);
        }
        WebViewUI webViewUIA = oVar.a();
        if (webViewUIA != null && (c3Var = webViewUIA.C1) != null && (h2Var = c3Var.f171766o1) != null) {
            ((n2) h2Var).a();
        }
        oVar.f424340r = false;
    }
}
