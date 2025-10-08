package com.tencent.mm.plugin.ball.ui;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.WindowManager;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.j4;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatBallCollapseView;
import com.tencent.mm.plugin.ball.view.FloatBallMaskAnimationView;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes13.dex */
public class n {

    /* renamed from: a */
    public final WindowManager f87899a;

    /* renamed from: b */
    public final zh1.x f87900b;

    /* renamed from: c */
    public FloatBallView f87901c;

    /* renamed from: d */
    public FloatMenuView f87902d;

    /* renamed from: e */
    public ContentFloatBallView f87903e;

    /* renamed from: f */
    public FloatBallMaskAnimationView f87904f;

    /* renamed from: g */
    public FloatBackgroundView f87905g;

    /* renamed from: h */
    public int f87906h;

    /* renamed from: i */
    public boolean f87907i;

    /* renamed from: j */
    public boolean f87908j = false;

    /* renamed from: k */
    public boolean f87909k = false;

    /* renamed from: l */
    public final boolean f87910l;

    /* renamed from: m */
    public final hi1.a f87911m;

    /* renamed from: n */
    public int f87912n;

    /* renamed from: o */
    public boolean f87913o;

    public n(Context context) {
        this.f87906h = 0;
        boolean z16 = q0.e().f87932g;
        this.f87910l = z16;
        this.f87912n = 1;
        this.f87913o = false;
        b bVar = new b(this);
        m2.j("MicroMsg.FloatBallContainer", "FloatBallContainer.constructor isMultiFloatBallMode: %s", Boolean.valueOf(z16));
        this.f87899a = (WindowManager) context.getSystemService("window");
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        this.f87900b = xVarDa;
        this.f87911m = new hi1.a();
        int iK = is4.a.k(context);
        this.f87906h = iK;
        xVarDa.g(iK);
        FloatBackgroundView floatBackgroundView = new FloatBackgroundView(context, null, 0, 6, null);
        this.f87905g = floatBackgroundView;
        ((CopyOnWriteArraySet) floatBackgroundView.f88022d).add(new l(this));
        FloatBallView floatBallView = new FloatBallView(context, null);
        this.f87901c = floatBallView;
        xVarDa.A(floatBallView);
        FloatBallView floatBallView2 = this.f87901c;
        ((CopyOnWriteArraySet) floatBallView2.f88134p).add(new g(this));
        this.f87901c.setFloatBallViewDelegate(new h(this));
        j(context);
        FloatMenuView floatMenuView = new FloatMenuView(context, null);
        this.f87902d = floatMenuView;
        if (z16) {
            floatMenuView.f88171i = this.f87905g;
            floatMenuView.f88172m = this.f87901c;
        }
        ((CopyOnWriteArraySet) floatMenuView.f88176q).add(new d(this));
        this.f87902d.setOnMeasuredListener(new e(this));
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().a0(0, bVar);
    }

    public static void a(n nVar, int i16) {
        m2.j("MicroMsg.FloatBallContainer", "whenOrientationChange new:%d, last:%d, %d", Integer.valueOf(i16), Integer.valueOf(nVar.f87912n), Integer.valueOf(nVar.f87902d.getMeasuredHeight()));
        if (nVar.f87912n == i16) {
            return;
        }
        nVar.f87912n = i16;
        if (nVar.f87902d.getVisibility() == 0) {
            nVar.f87902d.setVisibility(8);
            FloatBackgroundView floatBackgroundView = nVar.f87905g;
            if (floatBackgroundView != null) {
                floatBackgroundView.a(false);
            }
            nVar.d();
        }
    }

    public final void b() {
        if (q0.e().f87932g) {
            m2.j("MicroMsg.FloatBallContainer", "attachContentFloatBallViewInner", null);
            if (this.f87903e == null) {
                j(a3.f181960a);
            }
            this.f87903e.setVisibility(8);
            ContentFloatBallView contentFloatBallView = this.f87903e;
            j4.f().getClass();
            int i16 = j4.f87756i;
            j4.f().getClass();
            ji1.j.c(this.f87899a, contentFloatBallView, i16, j4.f87757m, null, null);
            Set<zh1.e0> setU0 = this.f87900b.u0();
            m2.j("MicroMsg.FloatBallContainer", "attachContentFloatBallViewInner, add floatBallViewListeners %s", Integer.valueOf(setU0.size()));
            for (zh1.e0 listener : setU0) {
                ContentFloatBallView contentFloatBallView2 = this.f87903e;
                if (contentFloatBallView2 != null) {
                    kotlin.jvm.internal.o.g(listener, "listener");
                    ((CopyOnWriteArraySet) contentFloatBallView2.f88010o).add(listener);
                }
            }
        }
    }

    public boolean c() {
        FloatMenuView floatMenuView = this.f87902d;
        return floatMenuView != null && floatMenuView.getVisibility() == 0;
    }

    public final void d() {
        boolean z16 = com.tencent.mm.app.x.INSTANCE.f51246n;
        boolean zJ = this.f87900b.j();
        boolean zV0 = this.f87900b.v0();
        m2.j("MicroMsg.FloatBallContainer", "checkShowFloatBallIfNeed, isAppForeground:%s, isQBFileViewPage:%s, isNoFloatBallPage", Boolean.valueOf(z16), Boolean.valueOf(zJ), Boolean.valueOf(zV0));
        if (zV0 || !(z16 || zJ)) {
            m2.j("MicroMsg.FloatBallContainer", "wechat not in foreground or qb file view page, ignore showing float ball", null);
            return;
        }
        this.f87901c.l0(false, null);
        if (this.f87910l) {
            this.f87901c.i0(true);
        }
        l(true);
    }

    public void e() {
        m2.j("MicroMsg.FloatBallContainer", "detachContentFloatBallFromWindow", null);
        if (this.f87903e != null) {
            m2.j("MicroMsg.FloatBallContainer", "detachContentFloatBallViewFromWindow", null);
            this.f87903e.t(false, null);
            WindowManager windowManager = this.f87899a;
            try {
                if (windowManager == null) {
                    m2.e("MicroMsg.FloatBallContainer", "detachContentFromWindowInternal, window manager is null", null);
                    return;
                }
                ContentFloatBallView contentFloatBallView = this.f87903e;
                if (contentFloatBallView != null) {
                    contentFloatBallView.I();
                    windowManager.removeView(this.f87903e);
                    this.f87903e = null;
                }
                FloatBallMaskAnimationView floatBallMaskAnimationView = this.f87904f;
                if (floatBallMaskAnimationView != null) {
                    m2.j("MicroMsg.FloatBallMaskAnimationView", "release", null);
                    try {
                        floatBallMaskAnimationView.f88079g = null;
                        WindowManager windowManager2 = floatBallMaskAnimationView.f88076d;
                        if (windowManager2 != null) {
                            windowManager2.removeView(floatBallMaskAnimationView);
                        }
                    } catch (Throwable th6) {
                        m2.n("MicroMsg.FloatBallMaskAnimationView", th6, "release exception", new Object[0]);
                    }
                    this.f87904f = null;
                }
                m2.j("MicroMsg.FloatBallContainer", "detachContentFromWindowInternal, detach all views", null);
            } catch (Exception e16) {
                m2.n("MicroMsg.FloatBallContainer", e16, "detachFromWindowInternal exception", new Object[0]);
            }
        }
    }

    public void f() {
        e();
        if (!this.f87901c.a0() && this.f87902d.getVisibility() != 0) {
            g();
            return;
        }
        if (this.f87901c.a0()) {
            boolean z16 = this.f87901c.f88156y1;
            m2.j("MicroMsg.FloatBallContainer", "detachFromWindow, hide floatBallView, needTranslateAnimation: %b", Boolean.valueOf(z16));
            if (z16) {
                this.f87901c.J(new a(this));
                return;
            } else {
                this.f87901c.I(false, null);
                g();
                return;
            }
        }
        if (this.f87902d.getVisibility() == 0) {
            m2.j("MicroMsg.FloatBallContainer", "detachFromWindow, hide floatMenuView", null);
            this.f87911m.a(1);
            this.f87902d.setCanAddFloatBallWhenHide(this.f87913o);
            this.f87913o = false;
            this.f87902d.c(null);
            g();
        }
    }

    public final void g() {
        WindowManager windowManager = this.f87899a;
        try {
            if (windowManager == null) {
                m2.e("MicroMsg.FloatBallContainer", "detachFromWindowInternal, window manager is null", null);
                return;
            }
            FloatBallView floatBallView = this.f87901c;
            if (floatBallView != null) {
                ((CopyOnWriteArraySet) floatBallView.f88134p).clear();
                floatBallView.M = false;
                floatBallView.Z1 = null;
                FloatBallCollapseView floatBallCollapseView = floatBallView.L;
                if (floatBallCollapseView != null) {
                    try {
                        WindowManager windowManager2 = floatBallCollapseView.f88064d;
                        if (windowManager2 != null) {
                            windowManager2.removeView(floatBallCollapseView);
                        }
                    } catch (Throwable th6) {
                        m2.n("MicroMsg.FloatBallCollapseView", th6, "releaseCollapseView exception", new Object[0]);
                    }
                }
                windowManager.removeView(this.f87901c);
            }
            ContentFloatBallView contentFloatBallView = this.f87903e;
            if (contentFloatBallView != null) {
                windowManager.removeView(contentFloatBallView);
                this.f87903e = null;
            }
            FloatBackgroundView floatBackgroundView = this.f87905g;
            if (floatBackgroundView != null) {
                windowManager.removeView(floatBackgroundView);
            }
            FloatMenuView floatMenuView = this.f87902d;
            if (floatMenuView != null) {
                windowManager.removeView(floatMenuView);
            }
            zh1.x xVar = this.f87900b;
            if (xVar != null) {
                xVar.o0();
            }
            m2.j("MicroMsg.FloatBallContainer", "detachFromWindowInternal, detach all views", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallContainer", e16, "detachFromWindowInternal exception", new Object[0]);
        }
    }

    public void h(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        if (this.f87901c != null) {
            m2.j("MicroMsg.FloatBallContainer", "hide FloatBallView, animation:%s", Boolean.valueOf(z16));
            this.f87901c.I(z16, animatorListenerAdapter);
        }
        FloatMenuView floatMenuView = this.f87902d;
        if (floatMenuView == null || floatMenuView.E) {
            return;
        }
        m2.j("MicroMsg.FloatBallContainer", "hide FloatMenuView, animation:%s", Boolean.valueOf(z16));
        this.f87902d.c(animatorListenerAdapter);
    }

    public final void i() {
        this.f87913o = false;
        m mVar = new m(this);
        FloatMenuView floatMenuView = this.f87902d;
        if (floatMenuView != null) {
            floatMenuView.c(mVar);
        }
    }

    public final void j(Context context) {
        if (q0.e().f87932g) {
            if (this.f87904f == null) {
                Context context2 = a3.f181960a;
                kotlin.jvm.internal.o.g(context2, "context");
                FloatBallMaskAnimationView floatBallMaskAnimationView = new FloatBallMaskAnimationView(context2, null);
                this.f87904f = floatBallMaskAnimationView;
                m2.j("MicroMsg.FloatBallMaskAnimationView", "attachMaskAnimationViewToWindow", null);
                ji1.j.c(floatBallMaskAnimationView.f88076d, floatBallMaskAnimationView, 0, 0, -1, -1);
            }
            kotlin.jvm.internal.o.g(context, "context");
            ContentFloatBallView contentFloatBallView = new ContentFloatBallView(context, null);
            this.f87903e = contentFloatBallView;
            contentFloatBallView.d(this.f87905g);
            ContentFloatBallView contentFloatBallView2 = this.f87903e;
            j jVar = new j(this);
            contentFloatBallView2.getClass();
            ((CopyOnWriteArraySet) contentFloatBallView2.f88010o).add(jVar);
            this.f87903e.setFloatBallViewDelegate(new k(this));
        }
    }

    public void k(List list, BallInfo ballInfo) throws Resources.NotFoundException {
        List listE = ji1.w.e(list);
        if (ji1.w.a(list)) {
            list.size();
        }
        Vector vector = (Vector) listE;
        vector.size();
        if (ji1.w.a(listE)) {
            BallInfo ballInfoJ = ji1.w.j(listE);
            if (ballInfoJ != null && vector.size() == 1) {
                m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged, hide FloatMenuView for VIDEO", null);
                FloatMenuView floatMenuView = this.f87902d;
                if (floatMenuView.getVisibility() == 8) {
                    m2.j("MicroMsg.FloatMenuView", "float menu already hide", null);
                } else {
                    floatMenuView.setVisibility(8);
                }
            }
            this.f87908j = true;
            boolean z16 = com.tencent.mm.app.x.INSTANCE.f51246n;
            boolean z17 = c() || this.f87900b.v0();
            if (!z16 || z17 || this.f87900b.Z()) {
                m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged, foreground:%s, canNotShowFloatBall:%s, forceHideAllFloatBall: %b", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(this.f87900b.Z()));
            } else {
                m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged, show FloatBallView %b", Boolean.valueOf(this.f87901c.f88156y1));
                FloatBallView floatBallView = this.f87901c;
                if (!floatBallView.f88156y1) {
                    floatBallView.m0(false, true, null);
                }
            }
            if (ballInfoJ != null && !c() && !this.f87900b.Z()) {
                m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged, show FloatBallView for VIDEO, nonHiddenSize: %d", Integer.valueOf(vector.size()));
                this.f87901c.l0(false, null);
            }
        } else {
            this.f87908j = false;
            if (this.f87902d.getVisibility() == 0) {
                m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged, hide FloatBallView and FloatMenuView", null);
                this.f87902d.c(null);
                this.f87901c.I(false, null);
            } else if (this.f87901c.a0()) {
                m2.j("MicroMsg.FloatBallContainer", "onFloatBallInfoChanged, hide FloatBallView", null);
                this.f87901c.I(false, null);
            }
        }
        FloatBallView floatBallView2 = this.f87901c;
        if (floatBallView2 != null) {
            floatBallView2.D(list, ballInfo);
        }
        FloatMenuView floatMenuView2 = this.f87902d;
        if (floatMenuView2 != null) {
            floatMenuView2.D(list, ballInfo);
        }
        this.f87911m.f261745b = list;
        o(list);
    }

    public final void l(boolean z16) {
        ContentFloatBallView contentFloatBallView;
        if (!this.f87909k || (contentFloatBallView = this.f87903e) == null) {
            return;
        }
        if (z16) {
            contentFloatBallView.K(false, false, null);
            return;
        }
        if (contentFloatBallView != null) {
            contentFloatBallView.h();
        }
        this.f87903e.t(false, null);
    }

    public void m(int i16) {
        ji1.j.d(i16, this.f87901c);
        ji1.j.d(i16, this.f87903e);
    }

    public final void n() {
        FloatBallView floatBallView = this.f87901c;
        if (floatBallView != null) {
            floatBallView.i0(true);
        }
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(java.util.List r3) throws android.content.res.Resources.NotFoundException {
        /*
            r2 = this;
            if (r3 == 0) goto L6c
            int r0 = r3.size()
            if (r0 != 0) goto L9
            goto L6c
        L9:
            r0 = 0
            java.lang.Object r0 = r3.get(r0)
            com.tencent.mm.plugin.ball.model.BallInfo r0 = (com.tencent.mm.plugin.ball.model.BallInfo) r0
            int r0 = r0.f87635e
            r1 = 2
            if (r0 == r1) goto L4c
            r1 = 6
            if (r0 == r1) goto L42
            r1 = 16
            if (r0 == r1) goto L38
            r1 = 23
            if (r0 == r1) goto L2e
            r1 = 50
            if (r0 == r1) goto L4c
            android.content.res.Resources r0 = com.tencent.mm.sdk.platformtools.a3.f181964e
            r1 = 2131777759(0x7f1058df, float:1.9187028E38)
            java.lang.String r0 = r0.getString(r1)
            goto L55
        L2e:
            android.content.res.Resources r0 = com.tencent.mm.sdk.platformtools.a3.f181964e
            r1 = 2131777783(0x7f1058f7, float:1.9187076E38)
            java.lang.String r0 = r0.getString(r1)
            goto L55
        L38:
            android.content.res.Resources r0 = com.tencent.mm.sdk.platformtools.a3.f181964e
            r1 = 2131777750(0x7f1058d6, float:1.918701E38)
            java.lang.String r0 = r0.getString(r1)
            goto L55
        L42:
            android.content.res.Resources r0 = com.tencent.mm.sdk.platformtools.a3.f181964e
            r1 = 2131777779(0x7f1058f3, float:1.9187068E38)
            java.lang.String r0 = r0.getString(r1)
            goto L55
        L4c:
            android.content.res.Resources r0 = com.tencent.mm.sdk.platformtools.a3.f181964e
            r1 = 2131777738(0x7f1058ca, float:1.9186985E38)
            java.lang.String r0 = r0.getString(r1)
        L55:
            int r3 = r3.size()
            r1 = 1
            if (r3 <= r1) goto L65
            android.content.res.Resources r3 = com.tencent.mm.sdk.platformtools.a3.f181964e
            r0 = 2131777778(0x7f1058f2, float:1.9187066E38)
            java.lang.String r0 = r3.getString(r0)
        L65:
            com.tencent.mm.plugin.ball.view.FloatBallView r3 = r2.f87901c
            android.widget.LinearLayout r3 = r3.f88141s
            r3.setContentDescription(r0)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.ui.n.o(java.util.List):void");
    }
}
