package com.tencent.mm.plugin.webview.ui.tools.floatball;

import com.tencent.mm.plugin.ball.model.BallInfo;
import rd5.t0;

/* loaded from: classes6.dex */
public final class e0 extends zh1.d0 {
    @Override // zh1.d0, zh1.c0
    public void M(BallInfo ballInfo) {
        String string;
        if (ballInfo == null || (string = ballInfo.G.getString("rawUrl")) == null) {
            return;
        }
        String string2 = ballInfo.G.getString("webviewCurrentProcess");
        String string3 = ballInfo.G.getString("float_ball_key");
        if (string3 == null) {
            return;
        }
        h0.f174146a.b(new y(string, string2, string3, ballInfo.B));
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
        String string;
        if (ballInfo == null || (string = ballInfo.G.getString("rawUrl")) == null) {
            return;
        }
        String string2 = ballInfo.G.getString("webviewCurrentProcess");
        String string3 = ballInfo.G.getString("float_ball_key");
        if (string3 == null) {
            return;
        }
        h0 h0Var = h0.f174146a;
        ((t0) t0.f344539d).h(new d0(new y(string, string2, string3, ballInfo.B)), "WebViewFloatBallThread");
    }
}
