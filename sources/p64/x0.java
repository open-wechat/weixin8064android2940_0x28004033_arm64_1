package p64;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class x0 extends zh1.d0 {
    @Override // zh1.d0, zh1.c0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
        if (ballInfo != null && ballInfo.f87634d == 36) {
            m2.j("MicroMsg.TextStatusMusicFloatBallUtil", "setTingFloatBallState show: false", null);
            y0.f325513c = false;
        }
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
        boolean z16 = false;
        if (ballInfo != null && ballInfo.f87634d == 36) {
            z16 = true;
        }
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).B(w0.f325475d);
        }
    }
}
