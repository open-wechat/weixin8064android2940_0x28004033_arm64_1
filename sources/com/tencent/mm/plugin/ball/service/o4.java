package com.tencent.mm.plugin.ball.service;

import android.app.Activity;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.ui.FloatBallProxyUI;

/* loaded from: classes13.dex */
public class o4 implements z4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m4 f87792b;

    public o4(m4 m4Var, int i16) {
        this.f87792b = m4Var;
        this.f87791a = i16;
    }

    public void a() {
        if (!this.f87792b.q1()) {
            wt.f0 f0Var = (wt.f0) bv4.n0.c(wt.f0.class);
            Activity activity = this.f87792b.f87776n.getActivity();
            m4 m4Var = this.f87792b;
            BallInfo ballInfo = m4Var.f87720d;
            boolean zR1 = m4Var.r1();
            com.tencent.mm.plugin.ball.ui.v0 v0Var = this.f87792b.f87725i;
            ((vt.i0) f0Var).getClass();
            FloatBallProxyUI.L6(activity, 1, ballInfo, zR1, v0Var);
            return;
        }
        m4 m4Var2 = this.f87792b;
        if (m4Var2.f87724h != null) {
            m4Var2.A1().f87671d = this.f87791a;
            this.f87792b.g0();
            m4 m4Var3 = this.f87792b;
            m4Var3.f87783u = false;
            BallInfo ballInfo2 = m4Var3.f87720d;
            ballInfo2.f87646s = false;
            m4Var3.f87724h.x0(ballInfo2, m4Var3.f87776n.getBitmap());
            this.f87792b.u2();
            if (!this.f87792b.f87776n.r()) {
                this.f87792b.f87776n.q(false);
                return;
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.ball.service.o4$$a
                @Override // java.lang.Runnable
                public final void run() {
                    o4 o4Var = this.f87793d;
                    o4Var.getClass();
                    o4Var.f87792b.j2(new p4(o4Var), false);
                }
            };
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(runnable, 200L, false);
        }
    }
}
