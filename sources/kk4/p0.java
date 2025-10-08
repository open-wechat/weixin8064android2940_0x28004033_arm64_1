package kk4;

import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class p0 extends d3 {

    /* renamed from: b */
    public final /* synthetic */ q0 f291078b;

    public p0(q0 q0Var, g0 g0Var) {
        this.f291078b = q0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void a(int i16, String str) {
        q0 q0Var = this.f291078b;
        GameWebPerformanceInfo gameWebPerformanceInfo = q0Var.f291096c.f174731z3;
        if (gameWebPerformanceInfo.H == 0) {
            gameWebPerformanceInfo.H = System.currentTimeMillis();
        }
        GameWebViewUI gameWebViewUI = q0Var.f291096c;
        d0 d0Var = gameWebViewUI.B3;
        if (d0Var.f291030g == 0) {
            d0Var.f291030g = System.currentTimeMillis();
        }
        gameWebViewUI.G3 = true;
        if (gameWebViewUI.H3) {
            gameWebViewUI.G3 = false;
            gameWebViewUI.H3 = false;
            x3.i(new m0(gameWebViewUI), 100L);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void c(int i16, String str) {
        q0 q0Var = this.f291078b;
        GameWebPerformanceInfo gameWebPerformanceInfo = q0Var.f291096c.f174731z3;
        if (gameWebPerformanceInfo.G == 0) {
            gameWebPerformanceInfo.G = System.currentTimeMillis();
        }
        d0 d0Var = q0Var.f291096c.B3;
        if (d0Var.f291029f == 0) {
            d0Var.f291029f = System.currentTimeMillis();
        }
    }
}
