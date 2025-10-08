package com.tencent.mm.plugin.ball.ui;

import android.view.WindowManager;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f87883d;

    /* renamed from: e */
    public final /* synthetic */ q0 f87884e;

    public i0(q0 q0Var, int i16) {
        this.f87884e = q0Var;
        this.f87883d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f87884e.f87929d;
        if (nVar != null) {
            int i16 = this.f87883d;
            FloatBallView floatBallView = nVar.f87901c;
            if (floatBallView == null || !nVar.f87908j) {
                return;
            }
            if (floatBallView.f88117e2) {
                m2.j("MicroMsg.FloatBallView", "collapseFloatBall isDragging and ignore", null);
                return;
            }
            m2.j("MicroMsg.FloatBallView", "collapseFloatBall collapseState: %s, collapseReason: %d", Integer.valueOf(floatBallView.M1), Integer.valueOf(i16));
            if (i16 == 1 || i16 == 2) {
                ji1.i.a();
            }
            if (!floatBallView.O1 || floatBallView.X()) {
                return;
            }
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) floatBallView.getLayoutParams();
            boolean z16 = floatBallView.f88138q1;
            int i17 = layoutParams.x;
            floatBallView.t0(z16, true, i17, layoutParams.y, floatBallView.y(floatBallView.Z(i17), true), layoutParams.y, false, i16, -1);
        }
    }
}
