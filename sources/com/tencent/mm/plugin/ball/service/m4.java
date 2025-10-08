package com.tencent.mm.plugin.ball.service;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallSizeAndPosInfo;
import com.tencent.mm.plugin.ball.view.FloatBallMaskAnimationView;
import com.tencent.mm.plugin.ball.view.FloatIndicatorView;
import com.tencent.mm.sdk.platformtools.z9;
import tw4.u7;

/* loaded from: classes13.dex */
public class m4 extends d {

    /* renamed from: n */
    public final wh1.w f87776n;

    /* renamed from: o */
    public fi1.h f87777o;

    /* renamed from: p */
    public com.tencent.mm.plugin.ball.ui.u0 f87778p;

    /* renamed from: q */
    public com.tencent.mm.plugin.ball.ui.p f87779q;

    /* renamed from: r */
    public fi1.b f87780r;

    /* renamed from: s */
    public wt.h0 f87781s;

    /* renamed from: t */
    public boolean f87782t = false;

    /* renamed from: u */
    public boolean f87783u = true;

    public m4(wh1.w wVar) {
        this.f87776n = wVar;
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void E1() {
        super.E1();
        this.f87783u = true;
        if (!this.f87782t && D1()) {
            wh1.w wVar = this.f87776n;
            if (wVar.j()) {
                Activity activity = wVar.getActivity();
                if (activity == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "doEnterPageAnimation, activity is null", null);
                } else {
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "doEnterPageAnimation, intent is null", null);
                    } else if (m2()) {
                        this.f87782t = true;
                        xh1.m.a(activity, false);
                        wt.h0 h0VarL2 = l2();
                        this.f87781s = h0VarL2;
                        if (h0VarL2 != null) {
                            wt.y yVar = new wt.y();
                            yVar.f416980c = intent;
                            k2(yVar, false);
                            yVar.f416978a = true;
                            yVar.f416979b = activity.getResources().getConfiguration().orientation == 1;
                            BallSizeAndPosInfo ballSizeAndPosInfoR = this.f87724h.r(this.f87720d);
                            yVar.f416983f = ballSizeAndPosInfoR.f87683e;
                            yVar.f416982e = ballSizeAndPosInfoR.f87682d;
                            BallInfo ballInfo = this.f87720d;
                            if ((ballInfo != null ? ballInfo.f87636f : 1) == 1 && D1()) {
                                yVar.f416986i = true;
                            }
                            yVar.f416988k = new di5.a() { // from class: com.tencent.mm.plugin.ball.service.m4$$b
                                @Override // di5.a
                                public final Object invoke() {
                                    this.f87785d.getClass();
                                    return null;
                                }
                            };
                            ((xh1.k) this.f87781s).d(yVar, null, new s4(this));
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "doEnterPageAnimation not enterFromFloatBallWithAnimation", null);
                    }
                }
            }
        }
        t2();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void F1() {
        super.F1();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void H1(boolean z16, int i16) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "onMenuFloatBallSelected, enter float ball", null);
            g2(new o4(this, i16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "onMenuFloatBallSelected, exit float ball", null);
        BallInfo ballInfoY1 = y1();
        if (ballInfoY1 == null) {
            return;
        }
        if (ballInfoY1.H != 0) {
            c2(true);
            return;
        }
        A1().f87677m = 8;
        g0();
        a0();
        q2();
        wh1.w wVar = this.f87776n;
        if (wVar.getActivity() != null) {
            u7.h(wVar.getActivity(), wVar.getActivity().getString(R.string.hl));
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void K1(int i16) {
        FloatIndicatorView floatIndicatorView;
        com.tencent.mm.plugin.ball.ui.u0 u0Var = this.f87778p;
        if (u0Var == null || (floatIndicatorView = u0Var.f87943c) == null) {
            return;
        }
        floatIndicatorView.a(i16, D1());
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void O1() {
        q2();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void P1() {
        this.f87783u = false;
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean R1() {
        if (this.f87723g) {
            return true;
        }
        Intent intent = this.f87776n.getIntent();
        if (intent != null) {
            return intent.getBooleanExtra("key_enter_from_float_ball", false);
        }
        return false;
    }

    public void g2(z4 z4Var) {
        if (z4Var != null) {
            ((o4) z4Var).a();
        }
    }

    public int h2(int i16) {
        if (i16 == 1) {
            return 4;
        }
        if (i16 == 2) {
            return 7;
        }
        return i16 == 3 ? 5 : 6;
    }

    public boolean i2(Runnable runnable) {
        if (this.f87776n.getActivity() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "doExitPageAnimation, activity is null", null);
            if (runnable != null) {
                runnable.run();
            }
            return false;
        }
        wt.h0 h0VarL2 = l2();
        this.f87781s = h0VarL2;
        if (h0VarL2 != null) {
            return j2(new t4(this, runnable), true);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "doExitPageAnimation, floatBallAnimationHelper is null", null);
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    public final boolean j2(k75.a aVar, boolean z16) {
        Point point;
        Point pointE;
        wh1.w wVar = this.f87776n;
        Activity activity = wVar.getActivity();
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PageFloatBallHelper", "doExitPageAnimation, activity is null", null);
            if (aVar != null) {
                aVar.a(null);
            }
            return false;
        }
        wt.h0 h0VarL2 = l2();
        this.f87781s = h0VarL2;
        if (h0VarL2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PageFloatBallHelper", "doExitPageAnimation, floatBallAnimationHelper is null", null);
            if (aVar != null) {
                aVar.a(null);
            }
            return false;
        }
        BallInfo ballInfo = this.f87720d;
        zh1.x xVar = this.f87724h;
        if (ballInfo != null && xVar != null && z16) {
            xVar.x0(ballInfo, wVar.getBitmap());
        }
        xh1.m.a(activity, false);
        boolean zF = wVar.f();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "doExitPageAnimation, needFloatMaskAnimation: %s", Boolean.valueOf(zF));
        BallInfo ballInfo2 = this.f87720d;
        if ((ballInfo2 != null ? ballInfo2.f87636f : 1) == 1 && D1() && zF && com.tencent.mm.sdk.platformtools.a3.m()) {
            PageFloatBallHelper$ExitPageAnimationInfo pageFloatBallHelper$ExitPageAnimationInfo = new PageFloatBallHelper$ExitPageAnimationInfo();
            pageFloatBallHelper$ExitPageAnimationInfo.f87704d = wVar.v();
            pageFloatBallHelper$ExitPageAnimationInfo.f87705e = wVar.o();
            pageFloatBallHelper$ExitPageAnimationInfo.f87706f = wVar.n();
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, pageFloatBallHelper$ExitPageAnimationInfo, x4.class, new v4(this));
            return true;
        }
        BallInfo ballInfo3 = this.f87720d;
        int i16 = ballInfo3 != null ? ballInfo3.f87636f : 1;
        wt.y yVar = new wt.y();
        k2(yVar, zF);
        if (i16 == 1 && D1()) {
            point = new Point(ji1.c0.f280154f, ji1.c0.f280155g);
            BallInfo ballInfo4 = this.f87720d;
            pointE = xVar.B(ballInfo4 != null ? ballInfo4.f87636f : 1, wVar.v(), wVar.o(), point);
            yVar.f416986i = true;
        } else {
            point = new Point(ji1.c0.f280151c, ji1.c0.f280152d);
            pointE = xVar.E();
            yVar.f416986i = false;
        }
        yVar.f416983f = pointE;
        yVar.f416982e = point;
        if (zF) {
            yVar.f416987j = 200L;
        }
        yVar.f416988k = new di5.a() { // from class: com.tencent.mm.plugin.ball.service.m4$$c
            @Override // di5.a
            public final Object invoke() {
                this.f87786d.n2();
                return null;
            }
        };
        boolean zF2 = ((xh1.k) this.f87781s).f(yVar, null, new u4(this, aVar));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "doExitPageAnimation ret %s", Boolean.valueOf(zF2));
        return zF2;
    }

    public final void k2(wt.y yVar, boolean z16) {
        wh1.w wVar = this.f87776n;
        View viewS = wVar.s();
        if (viewS == null && !wVar.p()) {
            yVar.f416981d = wVar.a();
            yVar.f416984g = null;
            yVar.f416985h = false;
        } else if (viewS != null) {
            yVar.f416981d = wVar.u();
            yVar.f416984g = viewS;
            yVar.f416985h = true;
        } else {
            yVar.f416981d = wVar.u();
            yVar.f416984g = null;
            yVar.f416985h = true;
        }
        if (z16) {
            wt.e0 e0Var = (wt.e0) bv4.n0.c(wt.e0.class);
            Bitmap bitmapN = wVar.n();
            vt.i0 i0Var = (vt.i0) e0Var;
            i0Var.getClass();
            com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
            FloatBallMaskAnimationView floatBallMaskAnimationView = nVar != null ? nVar.f87904f : null;
            i0Var.f385934d = floatBallMaskAnimationView;
            if (floatBallMaskAnimationView != null) {
                floatBallMaskAnimationView.setMaskBitmap(bitmapN);
            }
            Object obj = i0Var.f385934d;
            if (obj instanceof View) {
                yVar.f416981d = (View) obj;
            }
        }
    }

    public wt.h0 l2() {
        if (this.f87781s == null) {
            ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).getClass();
            this.f87781s = new xh1.k();
        }
        return this.f87781s;
    }

    public boolean m2() {
        return xh1.m.g(this.f87776n.getIntent());
    }

    public void n2() {
    }

    public boolean p2(int i16) {
        this.f87782t = false;
        if (!v2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "onClose, do not need animation", null);
            return false;
        }
        if (!B1() || this.f87724h == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "onClose, resume this ball", null);
        A1().f87677m = h2(i16);
        g0();
        this.f87720d.f87646s = false;
        u2();
        j2(new n4(this), true);
        return true;
    }

    public final void q2() {
        com.tencent.mm.plugin.ball.ui.p pVar = this.f87779q;
        if (pVar != null) {
            pVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallFadeInController", "stop FloatIndicatorController", null);
            pVar.f87922a.g(null);
        }
        if (C1()) {
            com.tencent.mm.plugin.ball.ui.u0 u0Var = new com.tencent.mm.plugin.ball.ui.u0(this.f87776n, this.f87777o);
            this.f87778p = u0Var;
            u0Var.c();
        }
    }

    public void r2() {
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.m(this.f87720d);
        }
        this.f87782t = false;
        com.tencent.mm.plugin.ball.ui.u0 u0Var = this.f87778p;
        if (u0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatIndicatorController", "stop FloatIndicatorController", null);
            com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.t0(u0Var));
            u0Var.f87941a.g(null);
        }
    }

    public void s2() {
        this.f87722f = false;
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.h0(this.f87720d);
        }
        if (this.f87720d != null) {
            T1();
            S1();
        }
    }

    public void t2() {
    }

    public final void u2() {
        c2(false);
        boolean zD1 = D1();
        if (!B1() || zD1) {
            BallInfo ballInfo = this.f87720d;
            if (ballInfo.f87634d == 20) {
                ballInfo.f87634d = ballInfo.f87635e;
                ballInfo.H = 0;
            }
            c1();
        }
    }

    public boolean v2() {
        if (!D1() || !B1()) {
            return false;
        }
        wh1.w wVar = this.f87776n;
        return wVar.i() && m2() && this.f87783u && !wVar.k();
    }

    @Override // com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        super.x(i16, str);
        this.f87776n.l(this.f87720d.f87634d);
        this.f87777o = new r4(this);
        this.f87780r = new q4(this);
        if (!C1()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "onCreate, do not support swipe to float ball", null);
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.ball.service.m4$$a
            @Override // java.lang.Runnable
            public final void run() {
                m4 m4Var = this.f87784d;
                BallInfo ballInfoY1 = m4Var.y1();
                boolean zD1 = m4Var.D1();
                wh1.w wVar = m4Var.f87776n;
                if (ballInfoY1 != null && !ballInfoY1.I && !zD1) {
                    com.tencent.mm.plugin.ball.ui.p pVar = new com.tencent.mm.plugin.ball.ui.p(wVar, m4Var.f87777o);
                    m4Var.f87779q = pVar;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallFadeInController", "start FloatBallFadeInController", null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallFadeInController", "float ball isSupportSwipeToFloatBall: %s", Boolean.valueOf(wVar.t()));
                    if (wVar.t()) {
                        wVar.g(new com.tencent.mm.plugin.ball.ui.o(pVar));
                        return;
                    }
                    return;
                }
                com.tencent.mm.plugin.ball.ui.u0 u0Var = new com.tencent.mm.plugin.ball.ui.u0(wVar, m4Var.f87777o);
                m4Var.f87778p = u0Var;
                u0Var.c();
                int iN = com.tencent.mm.sdk.platformtools.r4.H(m4Var.x1()).n("ActiveCount", 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "onCreate, activeCount:%s", Integer.valueOf(iN));
                FloatIndicatorView floatIndicatorView = m4Var.f87778p.f87943c;
                if (floatIndicatorView != null) {
                    floatIndicatorView.a(iN, zD1);
                }
            }
        };
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(runnable);
        }
    }
}
