package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import wq4.a72;
import wq4.rv3;

/* loaded from: classes3.dex */
public abstract class z0 extends d0 {
    public final String H;
    public final qp2.f I;

    /* renamed from: J */
    public final kotlinx.coroutines.x0 f113740J;
    public boolean K;
    public a72 L;
    public final oh5.g M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context) {
        super(context, false, null, 0.0f, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = "BaseLbsBottomPanelSheet";
        this.I = qp2.c.a(qp2.f.f338740d, context, null, 0L, null, 14, null);
        this.f113740J = kotlinx.coroutines.y0.b();
        this.K = true;
        this.M = oh5.h.a(new y0(this));
    }

    public static final void Q(z0 z0Var, float f16, float f17, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(z0Var.U(), "getPoiCityInfo: longitude:" + f16 + ", latitude:" + f17 + " isNeedLoadingToast: " + z16, null);
        rv3 rv3Var = new rv3();
        rv3Var.f409327d = f16;
        rv3Var.f409328e = f17;
        rv3Var.f409332i = 0;
        rv3Var.f409329f = 1;
        ((vb3.f) ((yo4.f) bv4.n0.c(yo4.f.class))).aa(6, rv3Var, false, new v0(z0Var, z16, f16, f17));
    }

    public static final void R(z0 z0Var, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(z0Var.U(), "getPoiInfoError isNeedLoadingToast: " + z16, null);
        if (z16) {
            Context context = z0Var.f111497e;
            tw4.u7.g(context, context.getString(R.string.dle));
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            p0Var.getClass();
            yc2.p0.Ma(p0Var, yc2.q3.V2, null, 0L, null, null, null, null, null, 252, null);
            z0Var.I.b();
        }
    }

    public static final void S(z0 z0Var) {
        com.tencent.mm.sdk.platformtools.m2.j(z0Var.U(), "handlePoiNoPermission", null);
        Context context = z0Var.f111497e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            if (!activity.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")) {
                tw4.e1.B(activity, activity.getString(R.string.hhm), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.sg), false, new w0(activity), new x0(z0Var));
            } else {
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                pp4.u.a(activity, "android.permission.ACCESS_FINE_LOCATION", 79, null, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        androidx.lifecycle.o lifecycle;
        super.F();
        com.tencent.mm.sdk.platformtools.m2.j(U(), "onDismiss isNeedRemove: " + this.K, null);
        if (this.K) {
            Context context = this.f111497e;
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
                return;
            }
            lifecycle.c((BaseLbsBottomPanelSheet$lifeObserver$2$1) ((oh5.n) this.M).getValue());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.o lifecycle2;
        super.I(d0Var, z16, i16);
        this.K = true;
        Context context = this.f111497e;
        boolean z17 = context instanceof MMActivity;
        MMActivity mMActivity = z17 ? (MMActivity) context : null;
        oh5.g gVar = this.M;
        if (mMActivity != null && (lifecycle2 = mMActivity.getLifecycle()) != null) {
            lifecycle2.c((BaseLbsBottomPanelSheet$lifeObserver$2$1) ((oh5.n) gVar).getValue());
        }
        MMActivity mMActivity2 = z17 ? (MMActivity) context : null;
        if (mMActivity2 == null || (lifecycle = mMActivity2.getLifecycle()) == null) {
            return;
        }
        lifecycle.a((BaseLbsBottomPanelSheet$lifeObserver$2$1) ((oh5.n) gVar).getValue());
    }

    public void T(boolean z16) {
        a72 a72Var = this.L;
        if (a72Var != null) {
            Y(a72Var);
        }
        if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(yt4.h0.LOCAION, yt4.g0.f439604o, new o0(this))) {
            return;
        }
        p0 p0Var = new p0(this);
        t0 t0Var = new t0(this, z16);
        u0 u0Var = new u0(this, z16);
        to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
        if (!c0Var.A3()) {
            p0Var.invoke();
        } else if (nt0.kc.a() - c0Var.D3() < 300000) {
            u0Var.invoke();
        } else {
            t0Var.invoke();
        }
    }

    public String U() {
        return this.H;
    }

    public final boolean V() {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", false)) {
            h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((g70.f) jVar2).getClass();
            if (!pp4.u.d(context2, "android.permission.ACCESS_COARSE_LOCATION", false)) {
                return false;
            }
        }
        return true;
    }

    public final boolean W() {
        boolean zSa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).sa(yt4.h0.LOCAION, yt4.g0.f439604o);
        boolean zV = V();
        com.tencent.mm.sdk.platformtools.m2.j(U(), "hadTotalPermission businessPermission: " + zSa + " sysPermission: " + zV, null);
        return zSa && zV;
    }

    public abstract void X(boolean z16);

    public abstract void Y(a72 a72Var);

    public abstract void Z(boolean z16);
}
