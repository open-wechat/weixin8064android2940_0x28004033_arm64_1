package com.tencent.mm.plugin.ball.service;

import android.app.Activity;
import android.graphics.Point;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.ui.FloatBallProxyUI;

/* loaded from: classes13.dex */
public class r4 implements fi1.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m4 f87800a;

    public r4(m4 m4Var) {
        this.f87800a = m4Var;
    }

    public int a(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "swipePageToFloatBall, swipePosX:%s", Float.valueOf(f16));
        m4 m4Var = this.f87800a;
        zh1.x xVar = m4Var.f87724h;
        if (xVar == null) {
            return 1;
        }
        BallInfo ballInfoP0 = xVar != null ? xVar.p0(m4Var.f87720d) : null;
        boolean z16 = ballInfoP0 != null;
        wh1.w wVar = m4Var.f87776n;
        if ((!z16 || ballInfoP0.I) && !m4Var.q1()) {
            wt.f0 f0Var = (wt.f0) bv4.n0.c(wt.f0.class);
            Activity activity = wVar.getActivity();
            BallInfo ballInfo = m4Var.f87720d;
            boolean zR1 = m4Var.r1();
            com.tencent.mm.plugin.ball.ui.v0 v0Var = m4Var.f87725i;
            ((vt.i0) f0Var).getClass();
            FloatBallProxyUI.L6(activity, 1, ballInfo, zR1, v0Var);
            return 2;
        }
        if (z16) {
            m4Var.A1().f87677m = 5;
        } else {
            m4Var.A1().f87671d = 1;
        }
        m4Var.g0();
        m4Var.f87783u = false;
        Point point = new Point(ji1.c0.f280151c, ji1.c0.f280152d);
        boolean zD1 = m4Var.D1();
        zh1.x xVar2 = m4Var.f87724h;
        Point pointB = zD1 ? xVar2.B(1, wVar.v(), wVar.o(), point) : null;
        if (pointB == null) {
            pointB = xVar2.E();
        }
        m4Var.f87720d.f87646s = false;
        m4Var.u2();
        com.tencent.mm.plugin.ball.ui.e0.a(wVar, pointB, point, f16, m4Var.f87780r);
        if (xVar2 == null) {
            return 3;
        }
        xVar2.q0(false);
        return 3;
    }
}
