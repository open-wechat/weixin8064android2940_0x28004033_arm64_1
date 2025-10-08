package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.d62;
import wq4.g52;
import wq4.h52;

/* loaded from: classes3.dex */
public final class n0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f107489p;

    /* renamed from: q, reason: collision with root package name */
    public long f107490q;

    /* renamed from: r, reason: collision with root package name */
    public final FrameLayout f107491r;

    /* renamed from: s, reason: collision with root package name */
    public final yc2.u f107492s;

    /* renamed from: t, reason: collision with root package name */
    public di5.a f107493t;

    /* renamed from: u, reason: collision with root package name */
    public final di5.p f107494u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ViewGroup rootView, aj0.c statusMonitor) {
        super(rootView, statusMonitor, null);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107489p = rootView;
        this.f107490q = -1L;
        this.f107491r = (FrameLayout) rootView.findViewById(R.id.i4p);
        this.f107492s = new yc2.u();
        com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        K0(8);
        this.f107494u = new e0(this);
    }

    public static void v1(n0 n0Var, String str, boolean z16, int i16, Object obj) {
        h90 h90Var;
        n0Var.getClass();
        zd2.f fVar = zd2.f.f443761h;
        n0Var.z1(fVar);
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "loadStartupVideo come complete.", null);
        n0Var.K0(8);
        zd2.w wVar = (zd2.w) n0Var.P0(zd2.w.class);
        zd2.f fVar2 = (zd2.f) wVar.f444284o.getValue();
        if (fVar2 == zd2.f.f443760g || fVar2 == fVar) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "stopLivingVideoPlayer state:" + fVar2, null);
            wVar.E3();
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("LiveAdVideoSlice", "stopLivingVideoPlayer return for invalid state:" + fVar2, null);
        }
        FrameLayout frameLayout = n0Var.f107491r;
        frameLayout.removeAllViews();
        t0 t0Var = (t0) n0Var.W0(t0.class);
        if (t0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoTimerPlugin", "hideProgressTimerTv", null);
            t0Var.f108329q.setVisibility(8);
            if (t0Var.f108330r.getVisibility() == 8) {
                t0Var.K0(8);
            }
        }
        if (!qb2.nc.f334681a.z() && (h90Var = (h90) n0Var.W0(h90.class)) != null) {
            h90Var.B1(false);
        }
        frameLayout.setOnTouchListener(null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            qb2.nc.f334695h.e(16, new g52(), new k0(this, h52.class), true);
            if (((zd2.w) P0(zd2.w.class)).C3()) {
                return;
            }
            ld2.u.n(this, null, null, new m0(this, null), 3, null);
        }
        yc2.u uVar = this.f107492s;
        if (iOrdinal == 83) {
            uVar.getClass();
            uVar.f434565b = nt0.kc.c();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("advertise_type", 3);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportStartupVideoEnter json: " + jSONObject, null);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434396x1, strR, 0L, null, null, null, null, null, 252, null);
            return;
        }
        if (iOrdinal == 123) {
            if (!(((zd2.o6) P0(zd2.o6.class)).f443975f.size() > 0) || ((zd2.w) P0(zd2.w.class)).C3()) {
                return;
            }
            ld2.u.n(this, null, null, new l0(this, null), 3, null);
            return;
        }
        switch (iOrdinal) {
            case 20:
                if (uVar.f434565b != 0) {
                    long jC = nt0.kc.c() - uVar.f434565b;
                    uVar.f434565b = 0L;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", 2);
                    jSONObject2.put("advertise_type", 3);
                    jSONObject2.put("watch_duration", jC);
                    String string2 = jSONObject2.toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    String strR2 = wk5.i0.r(string2, ",", ";", false);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportStartupVideoExit json: " + jSONObject2, null);
                    bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    yc2.p0.Ma((yc2.p0) mVarC2, yc2.q3.f434396x1, strR2, 0L, null, null, null, null, null, 252, null);
                    break;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportBannerExit return for bannerEnter:" + uVar.f434565b, null);
                    break;
                }
            case 21:
                ((zd2.w) P0(zd2.w.class)).f444281i = zd2.i.f443829e;
                if (((zd2.w) P0(zd2.w.class)).f444285p != null) {
                    this.f107491r.removeAllViews();
                    break;
                }
                break;
            case 22:
                ((zd2.w) P0(zd2.w.class)).f444281i = zd2.i.f443830f;
                break;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        K0(8);
        if (((zd2.w) P0(zd2.w.class)).C3()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "unMount handleStartupVideoStop", null);
            w1(((zd2.w) P0(zd2.w.class)).f444283n, false);
        }
        this.f107491r.removeAllViews();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final boolean s1() {
        if (t1() != zd2.f.f443760g) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "checkResumeVideoView return for state:" + t1(), null);
            return false;
        }
        zd2.h hVar = ((zd2.w) P0(zd2.w.class)).f444285p;
        if (hVar == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "reUsePlayerView view" + hVar, null);
        ViewParent parent = hVar.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "reUsePlayerView remove view:" + hVar, null);
            viewGroup.removeAllViews();
        }
        di5.p pVar = this.f107494u;
        hVar.setOnVideoSizeChange(pVar);
        hVar.setOnProgressChange(new f0(this));
        hVar.setOnFirstFrameRendered(new g0(this));
        hVar.setOnVideoError(new h0(this));
        hVar.setOnVideoComplete(new i0(this));
        K0(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = this.f107491r;
        frameLayout.addView(hVar, layoutParams);
        frameLayout.requestLayout();
        ((e0) pVar).invoke(Integer.valueOf(((zd2.w) P0(zd2.w.class)).f444286q), Integer.valueOf(((zd2.w) P0(zd2.w.class)).f444287r));
        t0 t0Var = (t0) W0(t0.class);
        if (t0Var != null) {
            ValueAnimator valueAnimator = t0Var.f108334v;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            t0Var.s1();
        }
        t0 t0Var2 = (t0) W0(t0.class);
        if (t0Var2 != null) {
            ValueAnimator valueAnimator2 = t0Var2.f108334v;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            t0Var2.s1();
        }
        return true;
    }

    public final zd2.f t1() {
        zd2.f fVar = (zd2.f) ((zd2.w) P0(zd2.w.class)).f444284o.getValue();
        return fVar == null ? zd2.f.f443757d : fVar;
    }

    public final zd2.h u1() {
        zd2.h hVar = ((zd2.w) P0(zd2.w.class)).f444285p;
        if (hVar instanceof zd2.h) {
            return hVar;
        }
        return null;
    }

    public final void w1(String str, boolean z16) {
        h90 h90Var = (h90) W0(h90.class);
        if (h90Var != null) {
            h90Var.B1(false);
        }
        zd2.f fVar = zd2.f.f443759f;
        z1(fVar);
        di5.a aVar = this.f107493t;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f107493t = null;
        K0(8);
        y72.r rVarF = y72.m.f432745a.f(U0().f422690d.f64551s);
        if (rVarF != null) {
            rVarF.g();
        }
        zd2.w wVar = (zd2.w) P0(zd2.w.class);
        zd2.f fVar2 = (zd2.f) wVar.f444284o.getValue();
        if (fVar2 == zd2.f.f443758e || fVar2 == zd2.f.f443762i || fVar2 == fVar) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "stopStartupVideoPlayer state:" + fVar2, null);
            wVar.E3();
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("LiveAdVideoSlice", "stopStartupVideoPlayer return for invalid state:" + fVar2, null);
        }
        FrameLayout frameLayout = this.f107491r;
        frameLayout.removeAllViews();
        frameLayout.setOnTouchListener(null);
    }

    public final void x1(d62 d62Var) {
        if (d62Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "loadLiveBg return for loadVideo:" + d62Var, null);
            return;
        }
        String string = d62Var.getString(4);
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "loadLiveBg return for url:".concat(string), null);
            return;
        }
        ImageView imageView = (ImageView) this.f107489p.findViewById(R.id.i4q);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        oe2.z3 z3Var = new oe2.z3(string, com.tencent.mm.plugin.finder.storage.f40.f119622f);
        kotlin.jvm.internal.o.d(imageView);
        dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.f319025d));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        ((zd2.w) P0(zd2.w.class)).f444278f.observe(this, new j0(this));
        ((zd2.w) P0(zd2.w.class)).f444284o.observe(this, new c0(this));
        ((zd2.w) P0(zd2.w.class)).f444282m.observe(this, new d0(this));
    }

    public final boolean y1(d62 d62Var, long j16, di5.a aVar) {
        vh0.p pVar;
        if (d62Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "loadVideo return for loadVideo:" + d62Var, null);
            return false;
        }
        ei0.v0 v0Var = qb2.nc.f334685c;
        if ((v0Var == null || (pVar = v0Var.D) == null || pVar.i()) ? false : true) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "loadVideo return for liveState nor normal mode", null);
            return false;
        }
        String string = d62Var.getString(3);
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "loadVideo return for url:".concat(string), null);
            return false;
        }
        ac2.l.f2427a.b(ac2.a.f2359f);
        zd2.w wVar = (zd2.w) P0(zd2.w.class);
        String string2 = d62Var.getString(0);
        wVar.f444283n = string2 != null ? string2 : "";
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "loadVideo start play startPositionMs:" + j16 + " duration:" + d62Var.getLong(2) + " url:" + string, null);
        K0(0);
        if (u1() == null) {
            zd2.w wVar2 = (zd2.w) P0(zd2.w.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            wVar2.f444285p = new zd2.h(context);
        }
        zd2.h hVarU1 = u1();
        if (hVarU1 != null) {
            hVarU1.B = System.currentTimeMillis();
            hVarU1.getPlayer().a(false);
        }
        zd2.h hVarU12 = u1();
        if (hVarU12 != null) {
            return hVarU12.u(d62Var, j16, new z(this, aVar));
        }
        return false;
    }

    public final void z1(zd2.f fVar) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "setAdVideoState value:" + fVar, null);
        ((zd2.w) P0(zd2.w.class)).f444284o.setValue(fVar);
    }
}
