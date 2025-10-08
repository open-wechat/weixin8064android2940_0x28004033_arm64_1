package com.tencent.mm.plugin.ball.ui;

import android.animation.AnimatorListenerAdapter;
import android.os.Looper;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.j4;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatBallCollapseView;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes13.dex */
public class q0 implements zh1.b0 {

    /* renamed from: h, reason: collision with root package name */
    public static q0 f87928h;

    /* renamed from: d, reason: collision with root package name */
    public n f87929d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f87930e = false;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f87931f = false;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f87932g = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa();

    public static q0 e() {
        synchronized (q0.class) {
            if (f87928h == null) {
                synchronized (q0.class) {
                    f87928h = new q0();
                }
            }
        }
        return f87928h;
    }

    @Override // zh1.b0
    public void D(List list, BallInfo ballInfo) {
        g0 g0Var = new g0(this, list, ballInfo);
        Boolean bool = ji1.w.f280213a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            g0Var.run();
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(g0Var);
        }
    }

    public final void a() {
        if (this.f87929d == null) {
            this.f87929d = new n(a3.f181960a);
            m2.j("MicroMsg.FloatBallUIManager", "attachFloatBallContainer new floatBallContainer", null);
            n nVar = this.f87929d;
            nVar.f87902d.setVisibility(8);
            nVar.f87905g.setVisibility(8);
            FloatBackgroundView floatBackgroundView = nVar.f87905g;
            WindowManager windowManager = nVar.f87899a;
            ji1.j.b(windowManager, floatBackgroundView);
            nVar.f87901c.setVisibility(8);
            FloatBallView floatBallView = nVar.f87901c;
            Boolean bool = ji1.w.f280213a;
            j4.f().getClass();
            ji1.j.c(windowManager, floatBallView, j4.f87752e, ji1.w.k(), null, null);
            FloatBallCollapseView floatBallCollapseView = nVar.f87901c.L;
            if (floatBallCollapseView != null) {
                m2.j("MicroMsg.FloatBallCollapseView", "attachFloatBallCollapseViewToWindow", null);
                ji1.j.c(floatBallCollapseView.f88064d, floatBallCollapseView, 0, 0, null, null);
            }
            ji1.j.b(windowManager, nVar.f87902d);
            nVar.b();
            Set<zh1.e0> setU0 = nVar.f87900b.u0();
            m2.j("MicroMsg.FloatBallContainer", "attachToWindow, add floatBallViewListeners %s", Integer.valueOf(setU0.size()));
            for (zh1.e0 listener : setU0) {
                FloatBallView floatBallView2 = nVar.f87901c;
                if (floatBallView2 != null) {
                    ((CopyOnWriteArraySet) floatBallView2.f88134p).add(listener);
                }
                ContentFloatBallView contentFloatBallView = nVar.f87903e;
                if (contentFloatBallView != null) {
                    kotlin.jvm.internal.o.g(listener, "listener");
                    ((CopyOnWriteArraySet) contentFloatBallView.f88010o).add(listener);
                }
            }
        }
        h();
    }

    public void b() {
        n nVar = this.f87929d;
        if (nVar == null) {
            m2.s("MicroMsg.FloatBallUIManager", "clearVOIPView, container is null", null);
            return;
        }
        FloatBallView floatBallView = nVar.f87901c;
        if (floatBallView != null) {
            m2.m("MicroMsg.FloatBallView", "clearCustomView", new Object[0]);
            FrameLayout frameLayout = floatBallView.f88149w;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
                floatBallView.f88137q = null;
                floatBallView.H1 = null;
                floatBallView.q0(false);
                if (!floatBallView.c0(floatBallView.f88114d)) {
                    floatBallView.setVisibility(8);
                }
                floatBallView.V = true;
            }
        }
    }

    public void c() {
        m2.j("MicroMsg.FloatBallUIManager", "detachFloatBallContainer", null);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            x3.h(new p0(this));
            return;
        }
        n nVar = this.f87929d;
        if (nVar != null) {
            nVar.f();
            this.f87929d = null;
        }
        h();
    }

    public final void d(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        FloatMenuView floatMenuView;
        n nVar = this.f87929d;
        boolean z17 = false;
        if (nVar != null) {
            FloatMenuView floatMenuView2 = nVar.f87902d;
            if (floatMenuView2 != null && floatMenuView2.getVisibility() == 0) {
                z17 = true;
            }
        }
        if (!z17) {
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationEnd(null);
                return;
            }
            return;
        }
        n nVar2 = this.f87929d;
        if (nVar2 == null || (floatMenuView = nVar2.f87902d) == null) {
            return;
        }
        if (z16) {
            floatMenuView.c(animatorListenerAdapter);
        } else if (floatMenuView.getVisibility() == 8) {
            m2.j("MicroMsg.FloatMenuView", "float menu already hide", null);
        } else {
            floatMenuView.setVisibility(8);
        }
    }

    public boolean f() {
        return this.f87929d != null;
    }

    public final void g(List list, List list2, List list3, BallInfo ballInfo) {
        zh1.x xVar;
        zh1.x xVar2;
        if (f()) {
            if (this.f87932g) {
                this.f87929d.k(list3, ballInfo);
                n nVar = this.f87929d;
                nVar.getClass();
                List listE = ji1.w.e(list2);
                if (ji1.w.a(list2)) {
                    list2.size();
                }
                ((Vector) listE).size();
                boolean z16 = false;
                if (ji1.w.a(listE)) {
                    boolean z17 = com.tencent.mm.app.x.INSTANCE.f51246n;
                    boolean z18 = nVar.c() || ((xVar2 = nVar.f87900b) != null && xVar2.v0());
                    nVar.f87909k = true;
                    if (!z17 || z18 || (xVar = nVar.f87900b) == null || xVar.Z()) {
                        Object[] objArr = new Object[3];
                        objArr[0] = Boolean.valueOf(z17);
                        objArr[1] = Boolean.valueOf(z18);
                        zh1.x xVar3 = nVar.f87900b;
                        if (xVar3 != null && xVar3.Z()) {
                            z16 = true;
                        }
                        objArr[2] = Boolean.valueOf(z16);
                        m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged-content, foreground:%s, canNotShowFloatBall:%s, forceHideAllFloatBall: %b", objArr);
                    } else {
                        m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged-content, show FloatBallView %b", Boolean.FALSE);
                        ContentFloatBallView contentFloatBallView = nVar.f87903e;
                        if (contentFloatBallView != null) {
                            contentFloatBallView.K(false, true, null);
                        }
                    }
                } else {
                    nVar.f87909k = false;
                    ContentFloatBallView contentFloatBallView2 = nVar.f87903e;
                    if (contentFloatBallView2 != null && contentFloatBallView2.getVisibility() == 0) {
                        m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged-content, hide FloatBallView", null);
                        nVar.f87903e.t(false, null);
                    }
                }
                ContentFloatBallView contentFloatBallView3 = nVar.f87903e;
                if (contentFloatBallView3 != null) {
                    contentFloatBallView3.D(list2, ballInfo);
                }
                nVar.o(list2);
            } else {
                this.f87929d.k(list, ballInfo);
            }
            h();
        }
    }

    public final void h() {
        n nVar = this.f87929d;
        if (nVar != null) {
            boolean z16 = this.f87930e;
            FloatBallView floatBallView = nVar.f87901c;
            if (floatBallView != null) {
                floatBallView.setNeedTranslateAnimation(z16);
            }
        }
        this.f87930e = false;
    }
}
