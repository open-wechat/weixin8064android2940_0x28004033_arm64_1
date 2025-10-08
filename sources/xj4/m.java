package xj4;

import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.core.n2;
import com.tencent.mm.plugin.webview.model.h2;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.base.MMFalseProgressBar;

/* loaded from: classes6.dex */
public final class m extends d3 {

    /* renamed from: b */
    public boolean f424320b = true;

    /* renamed from: c */
    public final /* synthetic */ o f424321c;

    public m(o oVar) {
        this.f424321c = oVar;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() {
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void m() {
        c3 c3Var;
        h2 h2Var;
        MMFalseProgressBar mMFalseProgressBar;
        o oVar = this.f424321c;
        WebViewUI webViewUIA = oVar.a();
        if (webViewUIA != null && (mMFalseProgressBar = webViewUIA.f173776n) != null) {
            mMFalseProgressBar.a();
        }
        WebViewUI webViewUIA2 = oVar.a();
        if (webViewUIA2 != null && (c3Var = webViewUIA2.C1) != null && (h2Var = c3Var.f171766o1) != null) {
            ((n2) h2Var).a();
        }
        this.f424320b = true;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void n() {
        WebViewUI webViewUIA;
        MMFalseProgressBar mMFalseProgressBar;
        o oVar = this.f424321c;
        if (!oVar.f424340r && (webViewUIA = oVar.a()) != null && (mMFalseProgressBar = webViewUIA.f173776n) != null) {
            mMFalseProgressBar.c();
        }
        this.f424320b = false;
    }
}
