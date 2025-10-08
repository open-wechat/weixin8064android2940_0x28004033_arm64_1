package com.tencent.mm.plugin.ball.ui;

import android.graphics.Point;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.j4;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes13.dex */
public class j extends zh1.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f87885a;

    public j(n nVar) {
        this.f87885a = nVar;
    }

    @Override // zh1.e0
    public void a(int i16, int i17, int i18, int i19, boolean z16, boolean z17, int i26, int i27, boolean z18, boolean z19) {
        n nVar;
        FloatBallView floatBallView;
        int i28;
        int i29;
        int i36;
        int i37;
        if (z16) {
            m2.j("MicroMsg.FloatBallContainer", "onBallSettled-content, x:%s, y:%s, height:%s, isDockLeft: %s, collapseState: %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i19), Boolean.valueOf(z17), Integer.valueOf(i26));
            j4 j4VarF = j4.f();
            j4VarF.getClass();
            if (i16 != j4.f87756i) {
                j4.f87756i = i16;
                r4.H(j4VarF.d()).x("content_pos_x", j4.f87756i);
            }
            if (i17 != j4.f87757m) {
                j4.f87757m = i17;
                r4.H(j4VarF.d()).x("content_pos_y", j4.f87757m);
            }
            if (z17 != j4.f87759o) {
                j4.f87759o = z17;
                r4.H(j4VarF.d()).C("content_dock_left", j4.f87759o);
            }
            if (j4.f87760p != i26) {
                j4.f87760p = i26;
                r4.H(j4VarF.d()).x("content_collapse_state", j4.f87760p);
            }
        }
        if (z19 && (floatBallView = (nVar = this.f87885a).f87901c) != null && floatBallView.a0()) {
            FloatBallView floatBallView2 = nVar.f87901c;
            zh1.l lVar = floatBallView2.Z1;
            if (lVar != null) {
                Point pointA = lVar.a(i16, i17);
                int i38 = pointA.x;
                int i39 = pointA.y;
                Point pointD = floatBallView2.Z1.d(i18, i19);
                int i46 = pointD.x;
                i29 = pointD.y;
                i36 = i46;
                i37 = i39;
                i28 = i38;
            } else {
                i28 = i16;
                i29 = i19;
                i36 = i18;
                i37 = i17;
            }
            Point pointX = floatBallView2.x(null, i28, i37, i36, i29, z17);
            if (pointX != null) {
                floatBallView2.z0(pointX.x, pointX.y, floatBallView2.f88112b2, false, true, false);
                floatBallView2.I0(floatBallView2.f88138q1, pointX.x, pointX.y, true, false);
            }
        }
    }

    @Override // zh1.e0
    public void b(BallInfo ballInfo, int i16, int i17) {
        m2.j("MicroMsg.FloatBallContainer", "onCollapseStateChanged-content old: %d, new: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (!zh1.j.a(i17)) {
            if (!(i17 == 0)) {
                return;
            }
        }
        FloatBackgroundView floatBackgroundView = this.f87885a.f87905g;
        if (floatBackgroundView != null) {
            floatBackgroundView.setDisableAlphaUpdate(false);
        }
    }

    @Override // zh1.e0
    public void c() {
        m2.j("MicroMsg.FloatBallContainer", "onCollapsedViewClicked-content", null);
        n nVar = this.f87885a;
        FloatMenuView floatMenuView = nVar.f87902d;
        if (floatMenuView != null && floatMenuView.getVisibility() == 0) {
            FloatBackgroundView floatBackgroundView = nVar.f87905g;
            if (floatBackgroundView != null) {
                floatBackgroundView.setDisableAlphaUpdate(true);
            }
            nVar.n();
        }
    }

    @Override // zh1.e0
    public void d(int i16, int i17) {
        n nVar = this.f87885a;
        m2.j("MicroMsg.FloatBallContainer", "onBallDragStart needProcessFloatViewFlags: %b", Boolean.valueOf(nVar.f87907i));
        if (nVar.f87907i) {
            ji1.j.a(131072, nVar.f87901c);
            ji1.j.a(131072, nVar.f87903e);
        }
        nVar.n();
    }

    @Override // zh1.e0
    public void f() {
        zh1.x xVar;
        n nVar = this.f87885a;
        m2.j("MicroMsg.FloatBallContainer", "onBallDragEnd needProcessFloatViewFlags: %b", Boolean.valueOf(nVar.f87907i));
        if (!nVar.f87907i || (xVar = nVar.f87900b) == null || xVar.u(true, new i(this))) {
            return;
        }
        nVar.m(131072);
    }

    @Override // zh1.e0
    public void h() {
        FloatBackgroundView floatBackgroundView = this.f87885a.f87905g;
        if (floatBackgroundView != null) {
            floatBackgroundView.a(false);
        }
    }
}
