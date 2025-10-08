package com.tencent.mm.plugin.ball.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes13.dex */
public class g extends zh1.f0 {

    /* renamed from: a, reason: collision with root package name */
    public int f87874a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f87875b;

    public g(n nVar) {
        this.f87875b = nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // zh1.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r13, int r14, int r15, int r16, boolean r17, boolean r18, int r19, int r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.ui.g.a(int, int, int, int, boolean, boolean, int, int, boolean, boolean):void");
    }

    @Override // zh1.e0
    public void b(BallInfo ballInfo, int i16, int i17) {
        if (ballInfo == null) {
            return;
        }
        m2.j("MicroMsg.FloatBallContainer", "onCollapseStateChanged current: %d, old: %d, new: %d", Integer.valueOf(this.f87874a), Integer.valueOf(i16), Integer.valueOf(i17));
        if ((this.f87874a == 0) && zh1.j.a(i17)) {
            com.tencent.mm.plugin.ball.service.h.b(ballInfo, 17);
        } else if (zh1.j.a(this.f87874a)) {
            if (i17 == 0) {
                com.tencent.mm.plugin.ball.service.h.b(ballInfo, 18);
            }
        }
        if (!zh1.j.a(i17)) {
            if (!(i17 == 0)) {
                return;
            }
        }
        this.f87874a = i17;
    }

    @Override // zh1.e0
    public void c() {
        m2.j("MicroMsg.FloatBallContainer", "onCollapsedViewClicked-normal", null);
        this.f87875b.n();
    }

    @Override // zh1.e0
    public void d(int i16, int i17) {
        n nVar = this.f87875b;
        m2.j("MicroMsg.FloatBallContainer", "onBallDragStart needProcessFloatViewFlags: %b", Boolean.valueOf(nVar.f87907i));
        if (nVar.f87907i) {
            ji1.j.a(131072, nVar.f87901c);
            ji1.j.a(131072, nVar.f87903e);
        }
        ContentFloatBallView contentFloatBallView = nVar.f87903e;
        if (contentFloatBallView != null && !contentFloatBallView.w()) {
            ContentFloatBallView.J(contentFloatBallView, false, contentFloatBallView.A, false, true, null, false, null, 116, null);
        }
        nVar.n();
    }

    @Override // zh1.f0, zh1.e0
    public void e() {
        m2.j("MicroMsg.FloatBallContainer", "onBallLongPressed", null);
        n nVar = this.f87875b;
        hi1.a aVar = nVar.f87911m;
        aVar.getClass();
        boolean z16 = x8.f182599a;
        aVar.f261744a = System.currentTimeMillis();
        nVar.l(false);
        nVar.f87901c.I(false, null);
        nVar.f87902d.setInLongPressMode(true);
        nVar.f87902d.h(null);
    }

    @Override // zh1.e0
    public void f() {
        zh1.x xVar;
        n nVar = this.f87875b;
        m2.j("MicroMsg.FloatBallContainer", "onBallDragEnd needProcessFloatViewFlags: %b", Boolean.valueOf(nVar.f87907i));
        if (!nVar.f87907i || (xVar = nVar.f87900b) == null || xVar.w(true, new f(this))) {
            return;
        }
        nVar.m(131072);
    }

    @Override // zh1.f0, zh1.e0
    public void g(MotionEvent motionEvent) {
        m2.j("MicroMsg.FloatBallContainer", "onBallLongPressTouchEvent", null);
        FloatMenuView floatMenuView = this.f87875b.f87902d;
        if (floatMenuView.f88185z) {
            int action = motionEvent.getAction();
            if (action != 1) {
                if (action == 2) {
                    floatMenuView.e(motionEvent);
                    return;
                } else {
                    if (action != 3) {
                        return;
                    }
                    m2.j("MicroMsg.FloatMenuView", "onBallLongPressTouchEvent, CANCEL(%s, %s)", Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
                    return;
                }
            }
            floatMenuView.e(motionEvent);
            View view = floatMenuView.C;
            if (view == null || !(view.getTag() instanceof BallInfo)) {
                m2.j("MicroMsg.FloatMenuView", "no lastTouchedItemView, call back pressed", null);
                floatMenuView.d();
            } else {
                floatMenuView.g(floatMenuView.C);
                BallInfo ballInfo = (BallInfo) floatMenuView.C.getTag();
                if (ballInfo.I) {
                    m2.j("MicroMsg.FloatMenuView", "passive ballInfo, call back pressed", null);
                    floatMenuView.d();
                } else {
                    ballInfo.M.f87677m = 2;
                    Iterator it = ((CopyOnWriteArraySet) floatMenuView.f88176q).iterator();
                    while (it.hasNext()) {
                        ((d) ((fi1.f) it.next())).a(ballInfo);
                    }
                }
            }
            floatMenuView.f88185z = false;
            floatMenuView.C = null;
            floatMenuView.D = -1;
        }
    }

    @Override // zh1.e0
    public void h() {
        m2.j("MicroMsg.FloatBallContainer", "onBallClicked", null);
        n nVar = this.f87875b;
        hi1.a aVar = nVar.f87911m;
        aVar.getClass();
        boolean z16 = x8.f182599a;
        aVar.f261744a = System.currentTimeMillis();
        if (nVar.f87910l) {
            nVar.f87901c.i0(false);
            ContentFloatBallView contentFloatBallView = nVar.f87903e;
            if (contentFloatBallView != null && contentFloatBallView.y() && nVar.f87903e.s() && nVar.f87903e.x()) {
                FloatBackgroundView floatBackgroundView = nVar.f87905g;
                if (floatBackgroundView != null) {
                    floatBackgroundView.setDisableAlphaUpdate(true);
                }
                ContentFloatBallView contentFloatBallView2 = nVar.f87903e;
                if (contentFloatBallView2 != null) {
                    contentFloatBallView2.h();
                }
            }
        } else {
            nVar.f87901c.I(false, null);
            nVar.l(false);
        }
        nVar.f87902d.setInLongPressMode(false);
        nVar.f87902d.h(null);
    }

    @Override // zh1.f0, zh1.e0
    public void onOrientationChange(int i16) {
        n.a(this.f87875b, i16);
    }
}
