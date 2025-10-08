package kk4;

import android.widget.ProgressBar;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.xweb.WebView;
import java.io.IOException;

/* loaded from: classes6.dex */
public class o0 extends b {

    /* renamed from: b */
    public final /* synthetic */ q0 f291077b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(q0 q0Var, g0 g0Var) {
        super(q0Var.f291096c);
        this.f291077b = q0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void c(WebView webView, String str) throws IOException {
        q0 q0Var = this.f291077b;
        GameWebPerformanceInfo gameWebPerformanceInfo = q0Var.f291096c.f174731z3;
        if (gameWebPerformanceInfo.F == 0) {
            gameWebPerformanceInfo.F = System.currentTimeMillis();
        }
        GameWebViewUI gameWebViewUI = q0Var.f291096c;
        d0 d0Var = gameWebViewUI.B3;
        if (d0Var.f291028e == 0) {
            d0Var.f291028e = System.currentTimeMillis();
        }
        ProgressBar progressBar = gameWebViewUI.f173784q;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        ((cm4.x) gameWebViewUI.f174724s3).h(webView, str);
        u uVar = this.f291020a.f174714r3.f291108f;
        uVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        v vVar = uVar.f291102a;
        vVar.f291105c = jCurrentTimeMillis;
        vVar.f291106d = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void h(WebView webView, String str) {
        q0 q0Var = this.f291077b;
        GameWebPerformanceInfo gameWebPerformanceInfo = q0Var.f291096c.f174731z3;
        if (gameWebPerformanceInfo.E == 0) {
            gameWebPerformanceInfo.E = System.currentTimeMillis();
        }
        GameWebViewUI gameWebViewUI = q0Var.f291096c;
        d0 d0Var = gameWebViewUI.B3;
        if (d0Var.f291027d == 0) {
            d0Var.f291027d = System.currentTimeMillis();
        }
        cm4.x xVar = (cm4.x) gameWebViewUI.f174724s3;
        xVar.getClass();
        xVar.f25346b = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.core.n1
    public void i(WebView webView, int i16, String str, String str2) {
        GameWebViewUI gameWebViewUI = this.f291077b.f291096c;
        int i17 = GameWebViewUI.I3;
        ProgressBar progressBar = gameWebViewUI.f173784q;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }
}
