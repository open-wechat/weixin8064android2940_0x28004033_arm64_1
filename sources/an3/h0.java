package an3;

import com.tencent.mm.plugin.webview.core.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public final class h0 extends n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f4663a;

    public h0(j0 j0Var) {
        this.f4663a = j0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void b(WebView webView, String str) {
        m();
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        m();
    }

    public final void m() {
        j0 j0Var = this.f4663a;
        if (j0Var.C) {
            return;
        }
        j0Var.C = true;
        m2.j("MicroMsg.ScanBoxDialog", "webViewReady showAfterWebViewReady: %b, pendingShow: %b", Boolean.valueOf(j0Var.B), Boolean.valueOf(j0Var.D));
        if (j0Var.B && j0Var.D) {
            j0Var.D = false;
            j0Var.show();
        }
    }
}
