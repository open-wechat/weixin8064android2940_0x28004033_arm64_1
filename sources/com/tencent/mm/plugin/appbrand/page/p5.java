package com.tencent.mm.plugin.appbrand.page;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.skyline.IRouteDoneCallback;
import com.tencent.skyline.PageConfig;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import ne.w$$c;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p5 extends r implements com.tencent.mm.plugin.appbrand.jsapi.t, ce {
    public w6 A;
    public final Class B;
    public String D;
    public String E;
    public ViewGroup F;
    public rd1.l G;
    public rd1.b H;
    public FrameLayout I;

    /* renamed from: J */
    public ba f81871J;
    public cb K;
    public za L;
    public x81.b M;
    public o N;
    public nb1.k T;
    public List U;
    public u2 W;

    /* renamed from: q1 */
    public String f81875q1;

    /* renamed from: r1 */
    public boolean[] f81876r1;

    /* renamed from: w1 */
    public be f81881w1;

    /* renamed from: z1 */
    public volatile androidx.lifecycle.y f81887z1;

    /* renamed from: z */
    public final int f81886z = R.id.w8;
    public WeakReference C = new WeakReference(null);
    public volatile boolean P = false;
    public volatile boolean Q = false;
    public volatile boolean R = false;
    public rd1.j0 S = null;
    public final le1.i V = new le1.i(this);
    public od X = null;
    public nb1.g Y = new com.tencent.mm.plugin.appbrand.platform.window.activity.r0();
    public boolean Z = false;

    /* renamed from: p0 */
    public boolean f81873p0 = false;

    /* renamed from: x0 */
    public final LinkedList f81882x0 = new LinkedList();

    /* renamed from: y0 */
    public int f81884y0 = -1;

    /* renamed from: l1 */
    public final wd1.d2 f81872l1 = new a6(this);

    /* renamed from: p1 */
    public kc1.m f81874p1 = null;

    /* renamed from: s1 */
    public final Object f81877s1 = new byte[0];

    /* renamed from: t1 */
    public int[] f81878t1 = new int[0];

    /* renamed from: u1 */
    public int[] f81879u1 = new int[0];

    /* renamed from: v1 */
    public Integer f81880v1 = null;

    /* renamed from: x1 */
    public final AtomicBoolean f81883x1 = new AtomicBoolean(false);

    /* renamed from: y1 */
    public boolean f81885y1 = false;

    public p5(Class cls) {
        this.B = cls;
    }

    private void h1(androidx.lifecycle.m mVar) {
        if (this.f81887z1 == null) {
            return;
        }
        if (androidx.lifecycle.m.ON_DESTROY != mVar || this.f81887z1.getLifecycle().b().a(androidx.lifecycle.n.CREATED)) {
            ((androidx.lifecycle.b0) this.f81887z1.getLifecycle()).f(mVar);
        }
    }

    public static Boolean x0(p5 p5Var, qd qdVar, String str, long j16) {
        Boolean bool;
        synchronized (p5Var.f81877s1) {
            p5Var.J0(qdVar);
            qd qdVar2 = qd.SWITCH_TAB;
            if (qdVar2 == qdVar && ((jd) p5Var.f81881w1).e(str)) {
                bool = Boolean.TRUE;
            } else {
                int componentId = ((m) p5Var.f81881w1).f81754e.isEmpty() ? p5Var.getComponentId() : Objects.hash(Integer.valueOf(super.hashCode()), Long.valueOf(System.currentTimeMillis()));
                if (qdVar2 == qdVar) {
                    ((jd) p5Var.f81881w1).g(str, componentId, j16);
                    bool = Boolean.TRUE;
                } else {
                    int iOrdinal = qdVar.ordinal();
                    if (iOrdinal == 3) {
                        ((m) p5Var.f81881w1).d();
                    } else if (iOrdinal == 5 || iOrdinal == 6) {
                        ((m) p5Var.f81881w1).f81754e.clear();
                    }
                    int iOrdinal2 = qdVar.ordinal();
                    if (iOrdinal2 == 2 || iOrdinal2 == 4 || iOrdinal2 == 8 || iOrdinal2 == 9) {
                        throw new UnsupportedOperationException("Unsupported openType:" + qdVar.name());
                    }
                    p5Var.f81881w1.v(new ae(str, componentId, j16));
                    bool = Boolean.TRUE;
                }
            }
        }
        return bool;
    }

    public void A0(qd qdVar, h21.f fVar) {
        int iL;
        db1.h hVar;
        db1.h hVar2;
        boolean zEqualsIgnoreCase = "custom".equalsIgnoreCase(fVar.f258318c);
        String str = fVar.f258322g;
        K0(zEqualsIgnoreCase);
        L1(fVar.f258316a);
        p(new x5(this, 1.0d));
        try {
            try {
                iL = zc1.z.l(fVar.f258319d);
            } catch (Exception unused) {
                iL = zc1.z.l(str);
            }
        } catch (Exception unused2) {
            iL = -1;
        }
        H1(iL);
        p(new b6(this, fVar.f258317b));
        if (Y0() != null && (hVar2 = (db1.h) Y0().s(db1.h.class)) != null) {
            hVar2.c(fVar.f258325j);
        }
        if (Y0() != null && (hVar = (db1.h) Y0().s(db1.h.class)) != null) {
            hVar.b(fVar.f258327l, str);
        }
        I1(!fVar.f258321f, rd1.h0.PageConfig);
        if (this.Z) {
            this.H.setNavHidden(true);
        }
    }

    public void A1() {
        za zaVar = this.L;
        if (zaVar != null) {
            zaVar.destroy();
        }
        ba baVar = this.f81871J;
        if (baVar != null) {
            baVar.getClass();
            v9 v9Var = new v9(baVar, 1000L, Boolean.FALSE);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                v9Var.a(null);
            }
            v9Var.a(baVar.f81392b);
        }
        rd1.b bVar = this.H;
        if (bVar != null) {
            bVar.g();
        }
        ViewGroup viewGroup = this.F;
        if (viewGroup != null) {
            viewGroup.removeAllViewsInLayout();
        }
        rd1.l lVar = this.G;
        if (lVar != null) {
            lVar.setActuallyVisible(false);
            this.G.removeAllViewsInLayout();
        }
        FrameLayout frameLayout = this.I;
        if (frameLayout != null) {
            frameLayout.removeAllViewsInLayout();
        }
        this.V.b(true);
        if (getRuntime() != null) {
            wd1.g2 g2VarW = getRuntime().W();
            ((t0.d) ((wd1.c0) g2VarW).f390603q).remove(this.f81872l1);
        }
        this.L = null;
        ba baVar2 = this.f81871J;
        if (baVar2 != null) {
            baVar2.h();
        }
        this.f81871J = null;
        this.F = null;
        this.G = null;
        this.I = null;
        this.H = null;
        this.N = null;
        x81.b bVar2 = this.M;
        if (bVar2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKeyBoardComponentView", "destroy view containers", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandKeyBoardComponentView", "clear views", null);
            zc1.k0.b(bVar2.f421451f);
            bVar2.f421452g = null;
            bVar2.f421450e = null;
            this.M = null;
        }
    }

    public void B0() {
        LinkedList linkedList = this.f81882x0;
        if (linkedList.size() > 0) {
            Iterator it = new LinkedList(linkedList).iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).cancel();
            }
        }
    }

    public void B1() {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public String C() {
        return "AppBrandPageView";
    }

    public void C0() {
        u2 u2Var = this.W;
        g3 pageContainer = u2Var != null ? u2Var.getPageContainer() : getRuntime() != null ? getRuntime().d0() : null;
        if (pageContainer != null && pageContainer.g0(this.W)) {
            y0();
        }
    }

    public void C1() {
        this.P = false;
    }

    public final boolean D0(int i16) {
        synchronized (this.f81877s1) {
            be beVar = this.f81881w1;
            if (beVar == null) {
                return false;
            }
            Iterator it = ((m) beVar).iterator();
            while (it.hasNext()) {
                if (i16 == ((ae) it.next()).f81368c) {
                    return true;
                }
            }
            return false;
        }
    }

    public void D1() {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public final void E(int i16, String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        if (c0Var == getF139120e() || c0Var == null) {
            a(i16, str);
        } else {
            super.E(i16, str, c0Var);
        }
    }

    public o E0() {
        nh5.a.g(null, com.tencent.mm.sdk.platformtools.x3.e());
        return new o(this);
    }

    public void E1() {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public final void F() {
        super.F();
        A1();
        s0();
        B0();
        AppBrandRuntime appBrandRuntime = (AppBrandRuntime) this.C.get();
        if (appBrandRuntime == null || appBrandRuntime.d0() == null) {
            return;
        }
        ia iaVar = appBrandRuntime.d0().f81564x;
        long jO0 = O0();
        iaVar.f81664c.remove(jO0);
        iaVar.f81662a.remove(jO0);
        iaVar.f81663b.remove(jO0);
    }

    public List F0() {
        return Collections.emptyList();
    }

    public void F1() {
        v0(new f6(this));
    }

    public View G0(ViewGroup viewGroup) {
        return null;
    }

    public void G1(boolean z16) {
    }

    public final boolean H0(final long j16, String str, final qd qdVar, final JSONObject jSONObject, final boolean z16) {
        boolean zBooleanValue;
        com.tencent.mm.plugin.appbrand.appcache.y3 y3VarD0;
        boolean z17;
        nh5.a.g(null, P1());
        try {
            zBooleanValue = x0(this, qdVar, str, j16).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            final ne.w wVar = (ne.w) ((db1.b) Y0().s(db1.b.class));
            final com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) wVar.F();
            boolean z18 = true;
            if (bVar == null || (y3VarD0 = bVar.d0()) == null) {
                z17 = true;
                z18 = false;
            } else {
                String strA = ue.a0.a(str);
                if (y3VarD0.d(strA)) {
                    bVar.N1(false);
                    h21.f fVarC = wVar.J().P().c(strA);
                    bVar.A0(qdVar, fVarC);
                    int iK = a.K(fVarC, wVar.J().P().g(), wVar.J().a0().n(), z16);
                    h21.l lVarD = wVar.J().P().d(strA);
                    PageConfig pageConfig = new PageConfig(iK, str, lVarD != null, lVarD != null ? lVarD.f258237a : 0, lVarD != null ? lVarD.f258238b : -1);
                    int iOrdinal = qdVar.ordinal();
                    if (iOrdinal == 0) {
                        z17 = true;
                        wVar.j0().appLaunch(wVar.M(), wVar.O(), pageConfig);
                    } else if (iOrdinal == 1) {
                        z17 = true;
                        wVar.j0().navigateTo(wVar.M(), wVar.O(), pageConfig, new ne.d0(wVar, new ne.a0(wVar, z16, j16, qdVar, jSONObject)));
                    } else if (iOrdinal == 3) {
                        z17 = true;
                        boolean z19 = wVar.M() == wVar.O();
                        ne.d0 d0Var = new ne.d0(wVar, new ne.b0(wVar, z16, j16, qdVar, jSONObject));
                        if (z19) {
                            wVar.j0().navigateTo(wVar.M(), wVar.O(), pageConfig, d0Var);
                        } else {
                            wVar.j0().redirectTo(wVar.M(), wVar.O(), pageConfig, d0Var);
                        }
                    } else if (iOrdinal == 5) {
                        z17 = true;
                        wVar.j0().reLaunch(wVar.M(), wVar.O(), pageConfig);
                        com.tencent.luggage.sdk.jsapi.component.b bVar2 = (com.tencent.luggage.sdk.jsapi.component.b) wVar.F();
                        Objects.requireNonNull(bVar2);
                        bVar2.q0(new Runnable() { // from class: ne.w$$d
                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                w wVar2 = wVar;
                                if (!z16) {
                                    wVar2.getClass();
                                } else if (wVar2.N() != null) {
                                    wVar2.N().q(j16, qdVar, jSONObject);
                                }
                            }
                        });
                    } else if (iOrdinal == 6) {
                        wVar.j0().autoReLaunch(wVar.M(), wVar.O(), pageConfig);
                        com.tencent.luggage.sdk.jsapi.component.b bVar3 = (com.tencent.luggage.sdk.jsapi.component.b) wVar.F();
                        Objects.requireNonNull(bVar3);
                        z17 = true;
                        bVar3.q0(new Runnable() { // from class: ne.w$$e
                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                w wVar2 = wVar;
                                if (!z16) {
                                    wVar2.getClass();
                                } else if (wVar2.N() != null) {
                                    wVar2.N().q(j16, qdVar, jSONObject);
                                }
                            }
                        });
                    } else {
                        if (iOrdinal != 7) {
                            throw new UnsupportedOperationException();
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageRendererSkylineImpl", "[perf] SkylineLogic.INSTANCE.switchTab", null);
                        wVar.j0().switchTab(wVar.M(), wVar.O(), pageConfig);
                        z17 = true;
                    }
                    z18 = z17;
                } else {
                    bVar.z0(qdVar);
                    wVar.X(strA);
                    bVar.q0(new w$$c(new ne.d0(wVar, new IRouteDoneCallback() { // from class: ne.w$$b
                        @Override // com.tencent.skyline.IRouteDoneCallback
                        public final void onDone() throws JSONException {
                            u2 u2VarN = wVar.N();
                            if (u2VarN == null) {
                                return;
                            }
                            u2VarN.q(j16, qdVar, jSONObject);
                            bVar.C0();
                        }
                    })));
                    z17 = true;
                }
            }
            if (z18) {
                return z17;
            }
        }
        return false;
    }

    public void H1(int i16) {
        p(new y5(this, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public final Map I() {
        if (Y0() != null) {
            return Y0().p();
        }
        return null;
    }

    public void I0(int i16, boolean z16) {
        for (com.tencent.mm.plugin.appbrand.menu.t0 t0Var : T0()) {
            if (t0Var != null && t0Var.f81029a == i16) {
                t0Var.f81031c = z16;
                return;
            }
        }
    }

    public void I1(final boolean z16, final rd1.h0 h0Var) {
        p(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.p5$$a
            @Override // java.lang.Runnable
            public final void run() {
                rd1.b bVar = this.f81888d.H;
                boolean z17 = z16;
                if (bVar == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageView", "setNavigationBarCapsule visible(%b) but null == getActionBar()", Boolean.valueOf(z17));
                } else {
                    bVar.l(z17, h0Var);
                }
            }
        });
    }

    public final void J0(qd qdVar) {
        synchronized (this.f81877s1) {
            boolean z16 = false;
            boolean z17 = qd.SWITCH_TAB == qdVar || ((qd.APP_LAUNCH == qdVar || qd.RE_LAUNCH == qdVar || qd.AUTO_RE_LAUNCH == qdVar) && (this.W instanceof x1));
            be beVar = this.f81881w1;
            if (beVar == null) {
                this.f81881w1 = z17 ? new jd(this) : new fe(this);
            } else {
                if (qd.REWRITE_ROUTE == qdVar || ((z17 && (beVar instanceof jd)) || ((!z17 && (beVar instanceof fe)) || (!z17 && (beVar instanceof jd) && beVar.size() >= 1)))) {
                    z16 = true;
                }
                nh5.a.g(null, z16);
            }
        }
    }

    public void J1(int i16) {
        p(new c6(this, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m
    public com.tencent.mm.plugin.appbrand.jsruntime.t K() {
        Context f139119d = getF139119d();
        za zaVarC = Y0() != null ? Y0().C(f139119d) : new pa(f139119d, new q9(this));
        this.L = zaVarC;
        return zaVarC;
    }

    public void K0(boolean z16) {
        this.f81885y1 = z16;
        ViewGroup.LayoutParams layoutParams = this.G.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.I.getLayoutParams();
        if (!(layoutParams instanceof RelativeLayout.LayoutParams) || !(layoutParams2 instanceof RelativeLayout.LayoutParams)) {
            if (this.f76753q) {
                throw new IllegalStateException("ActionBarContainer and Renderer's PageArea should be in RelativeLayout");
            }
            return;
        }
        ((RelativeLayout.LayoutParams) layoutParams).addRule(10);
        if (z16) {
            ((RelativeLayout.LayoutParams) layoutParams2).removeRule(3);
        } else {
            ((RelativeLayout.LayoutParams) layoutParams2).addRule(3, R.id.w9);
        }
        this.F.requestLayout();
        this.H.setFullscreenMode(this.f81885y1);
    }

    public void K1(boolean z16) {
        p(new d6(this, z16));
    }

    public final Activity L0() {
        nb1.g gVar = this.Y;
        return gVar instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.r0 ? ((com.tencent.mm.plugin.appbrand.platform.window.activity.r0) gVar).r() : mt4.a.a(getF139119d());
    }

    public void L1(String str) {
        p(new z5(this, str));
    }

    public final int M0() throws Throwable {
        Throwable th6;
        int i16;
        Throwable th7;
        Object obj;
        int componentId = 0;
        try {
            Object obj2 = this.f81877s1;
            synchronized (obj2) {
                try {
                    if (this.f81881w1 == null) {
                        try {
                            componentId = getComponentId();
                            int componentId2 = getComponentId();
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageView", "getCurrentPageId but null == mRenderPageContexts, componentId:%d", Integer.valueOf(componentId));
                            return componentId2;
                        } catch (Throwable th8) {
                            i16 = componentId;
                            componentId = 1;
                            th7 = th8;
                            obj = obj2;
                        }
                    } else {
                        int componentId3 = getComponentId();
                        try {
                            ae aeVar = (ae) ((m) this.f81881w1).f81754e.peekLast();
                            Objects.requireNonNull(aeVar);
                            return aeVar.f81368c;
                        } catch (Throwable th9) {
                            th7 = th9;
                            obj = obj2;
                            i16 = componentId3;
                        }
                    }
                } catch (Throwable th10) {
                    th7 = th10;
                    obj = obj2;
                    i16 = 0;
                }
                while (true) {
                    try {
                        try {
                            throw th7;
                        } catch (Throwable th11) {
                            th6 = th11;
                            if (componentId != 0) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageView", "getCurrentPageId but null == mRenderPageContexts, componentId:%d", Integer.valueOf(i16));
                            }
                            throw th6;
                        }
                    } catch (Throwable th12) {
                        th7 = th12;
                    }
                }
            }
        } catch (Throwable th13) {
            th6 = th13;
            i16 = 0;
        }
    }

    public void M1(String str) {
        v0(new g6(this, str));
    }

    public final int N0() {
        int size;
        synchronized (this.f81877s1) {
            be beVar = this.f81881w1;
            size = beVar == null ? 0 : beVar.size();
        }
        return size;
    }

    public void N1(boolean z16) {
        boolean[] zArr = this.f81876r1;
        if (zArr == null || zArr[0] != z16) {
            this.f81876r1 = new boolean[]{z16};
        }
    }

    public final long O0() {
        long j16;
        synchronized (this.f81877s1) {
            Objects.requireNonNull(this.f81881w1);
            ae aeVar = (ae) ((m) this.f81881w1).f81754e.peekLast();
            Objects.requireNonNull(aeVar);
            j16 = aeVar.f81369d;
        }
        return j16;
    }

    public void O1(nb1.g gVar) {
        this.Y = gVar;
        if (gVar != null) {
            if (Y0() != null) {
                Y0().D(gVar);
            }
            nb1.k kVar = this.T;
            if (kVar != null) {
                kVar.g();
                this.T = null;
                Q0();
            }
        }
    }

    public final Object P0(Class cls) {
        if (Y0() != null) {
            return Y0().s(cls);
        }
        return null;
    }

    public boolean P1() {
        db1.b bVar = (db1.b) Y0().s(db1.b.class);
        if (bVar == null) {
            return false;
        }
        bVar.getClass();
        return true;
    }

    public final nb1.k Q0() {
        nb1.k kVar = this.T;
        if (kVar != null) {
            return kVar;
        }
        nb1.g gVar = this.Y;
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageView", "getFullscreenImpl NULL windowAndroid, appId[%s] url[%s]", getAppId(), e1());
            return null;
        }
        nb1.k kVarCreateFullscreenHandler = gVar.createFullscreenHandler(new r5(this));
        this.T = kVarCreateFullscreenHandler;
        kVarCreateFullscreenHandler.d(new s5(this));
        return this.T;
    }

    public boolean Q1(String str) {
        db1.b bVar = (db1.b) Y0().s(db1.b.class);
        return bVar != null && ne.d1.a(((ne.w) bVar).J(), str);
    }

    public final ViewGroup R0() {
        return this.K.getContainer();
    }

    public com.tencent.mm.plugin.appbrand.widget.input.w4 S0() {
        if (getF139119d() instanceof com.tencent.mm.plugin.appbrand.widget.input.w4) {
            return (com.tencent.mm.plugin.appbrand.widget.input.w4) getF139119d();
        }
        return null;
    }

    public final List T0() {
        if (this.U == null) {
            this.U = F0();
        }
        return this.U;
    }

    public com.tencent.mm.plugin.appbrand.menu.t0 U0(int i16) {
        for (com.tencent.mm.plugin.appbrand.menu.t0 t0Var : T0()) {
            if (t0Var != null && t0Var.f81029a == i16) {
                return t0Var;
            }
        }
        return null;
    }

    public String V0() {
        rd1.b bVar = this.H;
        CharSequence mainTitle = bVar == null ? null : bVar.getMainTitle();
        return mainTitle != null ? mainTitle.toString() : "";
    }

    public final h21.f W0() {
        h21.r rVarP;
        AppBrandRuntime runtime = getRuntime();
        if (runtime == null || (rVarP = runtime.P()) == null) {
            return null;
        }
        return rVarP.c(e1());
    }

    public String X0() {
        return W0().f258328m;
    }

    public final w6 Y0() {
        Class cls = this.B;
        if (cls == null) {
            return null;
        }
        w6 w6Var = this.A;
        if (w6Var != null) {
            return w6Var;
        }
        w6 w6Var2 = (w6) new hn5.b(cls, cls).d(this).f263458b;
        this.A = w6Var2;
        return w6Var2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d0
    public final boolean Z() {
        if (Y0() == null) {
            return this.Q;
        }
        db1.i iVar = (db1.i) Y0().s(db1.i.class);
        if (iVar == null) {
            return false;
        }
        pc pcVar = (pc) iVar;
        return pcVar.i0() != null && pcVar.i0().s0();
    }

    public Bitmap Z0() {
        return a1(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m, com.tencent.mm.plugin.appbrand.jsapi.l
    public final void a(int i16, String str) {
        if (Y0() == null || !Y0().a(i16, str)) {
            super.E(i16, str, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.d0
    public final boolean a0() {
        if (Y0() == null) {
            return getRuntime() == null;
        }
        db1.i iVar = (db1.i) Y0().s(db1.i.class);
        return iVar != null && ((pc) iVar).d0();
    }

    public Bitmap a1(boolean z16) {
        za zaVar = this.L;
        if (zaVar == null) {
            return null;
        }
        Bitmap bitmapB = ee.b(zaVar.getWrapperView());
        if (bitmapB != null && !z16) {
            ViewGroup viewGroupR0 = R0();
            ee.a(viewGroupR0, viewGroupR0, new Canvas(bitmapB));
        }
        return bitmapB;
    }

    public int b1() {
        return 0;
    }

    public com.tencent.mm.plugin.appbrand.t8 c1() {
        if (getRuntime() == null) {
            return null;
        }
        return getRuntime().g0();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) {
        AppBrandRuntime appBrandRuntime = (AppBrandRuntime) this.C.get();
        if (appBrandRuntime == null || appBrandRuntime.g0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageView", "publish runtime destroyed, event %s", str);
        } else if (Y0() == null || !Y0().d(str, str2, iArr)) {
            appBrandRuntime.g0().i0(str, str2, getComponentId(), 0);
        }
    }

    public x81.b d1() {
        x81.b bVar = this.M;
        if (bVar != null) {
            return bVar;
        }
        x81.b bVar2 = new x81.b(getRuntime() == null ? getF139119d() : getRuntime().f70463d, this);
        this.M = bVar2;
        return bVar2;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final void e(String str, String str2, int i16) {
        if (Y0() == null) {
            com.tencent.mm.plugin.appbrand.jsapi.i iVar = this.f76755s;
            if (iVar != null ? iVar.c(str, getF139120e()) : true) {
                com.tencent.mm.plugin.appbrand.jsapi.se.a(getF139120e(), str, str2, i16, 0);
                return;
            }
            return;
        }
        if (Y0().e(str, str2, i16)) {
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.i iVar2 = this.f76755s;
        if (iVar2 != null ? iVar2.c(str, getF139120e()) : true) {
            com.tencent.mm.plugin.appbrand.jsapi.se.a(getF139120e(), str, str2, i16, 0);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.y
    public nb1.g e0() {
        return this.Y;
    }

    public final String e1() {
        synchronized (this.f81877s1) {
            try {
                if (N0() < 1) {
                    return this.D;
                }
                ae aeVar = (ae) ((m) this.f81881w1).f81754e.peekLast();
                Objects.requireNonNull(aeVar);
                return aeVar.f81367b;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    public final String f1() {
        synchronized (this.f81877s1) {
            try {
                if (N0() < 1) {
                    return this.E;
                }
                ae aeVar = (ae) ((m) this.f81881w1).f81754e.peekLast();
                Objects.requireNonNull(aeVar);
                return aeVar.f81366a;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    public final String g1() {
        db1.e eVar = (db1.e) P0(db1.e.class);
        if (eVar != null) {
            return eVar.getRequestedOrientation();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public final int getComponentId() {
        int i16;
        synchronized (this.f81877s1) {
            int[] iArr = this.f81879u1;
            if (iArr == null || iArr.length <= 0) {
                Integer num = this.f81880v1;
                if (num != null) {
                    this.f81879u1 = new int[]{num.intValue()};
                } else {
                    this.f81879u1 = new int[]{Objects.hash(Integer.valueOf(super.hashCode()), Long.valueOf(System.currentTimeMillis()))};
                }
                int[] iArr2 = this.f81878t1;
                if (iArr2 == null || iArr2.length <= 0) {
                    this.f81878t1 = new int[]{this.f81879u1[0]};
                }
            }
            i16 = this.f81879u1[0];
        }
        return i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public final View getContentView() {
        return this.F;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public com.tencent.mm.plugin.appbrand.jsapi.s getCustomViewContainer() {
        return this.f81871J;
    }

    public AppBrandRuntime getRuntime() {
        return (AppBrandRuntime) this.C.get();
    }

    public void i1() {
        o oVar = this.N;
        if (oVar != null) {
            if (oVar.f81832c) {
                this.H.setNavHidden(true);
            }
            o oVar2 = this.N;
            if (oVar2 != null) {
                oVar2.f81831b = true;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        if (!this.P) {
            return false;
        }
        AppBrandRuntime runtime = getRuntime();
        return runtime != null && !runtime.q0();
    }

    public void j1(Context context, AppBrandRuntime appBrandRuntime) {
        this.C = new WeakReference(appBrandRuntime);
        this.P = true;
        this.N = E0();
        this.f81887z1 = new h6(this);
        O1(appBrandRuntime.k0());
        ConcurrentLinkedDeque concurrentLinkedDeque = appBrandRuntime.D;
        ConcurrentLinkedDeque concurrentLinkedDeque2 = this.f76749m;
        concurrentLinkedDeque2.clear();
        concurrentLinkedDeque2.addAll(concurrentLinkedDeque);
        N();
        M();
        this.f76755s = new com.tencent.mm.plugin.appbrand.jsapi.i() { // from class: com.tencent.mm.plugin.appbrand.page.p5$$b
            @Override // com.tencent.mm.plugin.appbrand.jsapi.i
            public final boolean c(String str, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
                p5 p5Var = this.f81891a;
                if (c0Var == null) {
                    p5Var.getClass();
                } else if (c0Var != p5Var.getF139120e() && (p5Var.c1() == null || c0Var != p5Var.c1().getF139120e())) {
                    if ((c0Var instanceof za) && ((za) c0Var).getPageView() == p5Var && p5Var.getF139120e() == null) {
                        return false;
                    }
                    String str2 = String.format(Locale.ENGLISH, "checkIsActivatedForEval, weired with worker(%s), appId:%s, api:%s", c0Var, p5Var.getAppId(), str);
                    if (p5Var.f76753q) {
                        nh5.a.h(str2);
                        throw null;
                    }
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageView", str2, null);
                }
                return true;
            }
        };
        if (Y0() != null) {
            Context context2 = getRuntime().f70463d;
            View view = (View) je.g.a("AppBrandPageViewProfile| onCreateView", new i6(this, context2));
            je.g.b("AppBrandPageViewProfile| onViewCreated", new j6(this, context2, view));
            je.g.b("AppBrandPageViewProfile| initActionBar", new k6(this));
            this.I = (FrameLayout) view;
            this.K = Y0().j();
            this.f81871J = Y0().getCustomViewContainer();
        }
        cb1.v vVar = appBrandRuntime.f70493y;
        vVar.getClass();
        cb1.l lVar = new cb1.l(vVar, this);
        cb1.m mVar = vVar.f21693k;
        mVar.getClass();
        mVar.f21613a.put(hashCode(), lVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageView", "AppBrandPageViewProfile| dispatchStart", null);
        if (Y0() != null) {
            Y0().x();
        }
    }

    public boolean k1() {
        return false;
    }

    public boolean l1() {
        return false;
    }

    public boolean m1() {
        if (Y0() != null) {
            return Y0().b();
        }
        return false;
    }

    public boolean n1(long j16, String str, qd qdVar) {
        boolean z16;
        boolean z17;
        synchronized (this.f81877s1) {
            try {
                J0(qdVar);
                Objects.requireNonNull(this.f81881w1);
                if (this.f81875q1 == null) {
                    boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    this.f81875q1 = str == null ? "" : str;
                    Iterator it = ((m) this.f81881w1).iterator();
                    z16 = true;
                    while (((ue.g) it).hasNext()) {
                        ae aeVar = (ae) ((n) it).next();
                        if (ym5.l.c(aeVar.f81366a, str) && aeVar.f81368c == getComponentId()) {
                            z16 = false;
                        }
                    }
                    if (z16) {
                        nh5.a.g(null, ((m) this.f81881w1).f81754e.isEmpty());
                    }
                } else {
                    ((m) this.f81881w1).f81754e.clear();
                    z16 = true;
                }
                if (!z16) {
                    z17 = false;
                } else if (P1()) {
                    z17 = true;
                } else {
                    this.f81881w1.v(new ae(str, getComponentId(), j16));
                    z17 = false;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        if (z17) {
            H0(j16, str, qdVar, null, false);
        }
        this.D = ue.a0.a(str);
        this.E = str;
        this.L.setXWebKeyboardImpl(new t5(this));
        if (Y0() != null) {
            return Y0().k(str, qdVar);
        }
        z0(qdVar);
        if (d0().d(this.D)) {
            return true;
        }
        y1(str);
        v1("onPageScriptNotFound");
        return false;
    }

    public boolean o1() {
        w6 w6VarY0 = Y0();
        if (this.T.g()) {
            if (w6VarY0 != null) {
                w6VarY0.e("onRequestExitFullscreen", "", 0);
            }
            return true;
        }
        if (w6VarY0 == null || !w6VarY0.u()) {
            return j0();
        }
        return true;
    }

    public final void p1() {
        this.R = false;
        if (Y0() != null) {
            Y0().l();
        }
        B1();
        l0();
        h1(androidx.lifecycle.m.ON_PAUSE);
        h1(androidx.lifecycle.m.ON_STOP);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public com.tencent.mm.plugin.appbrand.jsapi.s q(boolean z16) {
        return z16 ? getRuntime().f70485u1 : this.f81871J;
    }

    public View q1() {
        return null;
    }

    public View r1(Context context) {
        return null;
    }

    public final void s1() {
        C1();
        if (Y0() != null) {
            Y0().n();
        }
        m0();
        h1(androidx.lifecycle.m.ON_DESTROY);
    }

    public void t1(boolean z16, Map map, qd qdVar, JSONObject jSONObject) throws JSONException {
        int iM0;
        int componentId;
        int iOptInt;
        int i16;
        boolean z17 = true;
        if (!z16) {
            if (this.f81876r1 == null) {
                this.f81876r1 = new boolean[]{Y0() != null && Y0().f()};
            }
            if (this.f81876r1[0]) {
                map.put("notFound", Boolean.TRUE);
            }
            if (qd.REWRITE_ROUTE == qdVar) {
                synchronized (this.f81877s1) {
                    getComponentId();
                    i16 = this.f81878t1[0];
                }
                map.put("originalWebviewId", Integer.valueOf(i16));
            }
            if (jSONObject != null && (iOptInt = jSONObject.optInt(u6.f82035c, -1)) != -1) {
                map.put("originalWebviewId", Integer.valueOf(iOptInt));
            }
            w6 w6VarY0 = Y0();
            if (w6VarY0 != null) {
                w6VarY0.w(map, qdVar);
            }
        }
        if (P1()) {
            synchronized (this.f81877s1) {
                iM0 = M0();
                componentId = getComponentId();
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("pageId", iM0);
                jSONObject.put("windowId", componentId);
                if (iM0 != componentId) {
                    z17 = false;
                }
                jSONObject.put("isNewEngineHomePage", z17);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageView", "dispatchRouteImpl, event:%s, type:%s, put viewId for customRoute, get exception:%s", e16);
            }
            map.put("singlePageData", jSONObject);
        }
    }

    public final void u1() {
        com.tencent.mm.plugin.appbrand.utils.n4 n4Var;
        O1(getRuntime().k0());
        this.R = true;
        if (Y0() != null) {
            Y0().o();
        }
        D1();
        n0();
        AppBrandRuntime runtime = getRuntime();
        if (runtime == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.SafeScreenShotRecordSwitcher", "get, runtime is null", null);
            n4Var = null;
        } else {
            n4Var = runtime.K1;
        }
        if (n4Var != null) {
            h21.f fVarW0 = W0();
            boolean z16 = fVarW0 != null && "hidden".equals(fVarW0.f258331p);
            boolean z17 = n4Var.f85268c;
            com.tencent.mm.sdk.platformtools.m2.j(n4Var.f85267b, "setHiddenInBackgroundSwitch, runtimeSwitch: " + z17 + ", pageSwitch: " + z16, null);
            if (z17 || z16) {
                n4Var.b();
            } else {
                n4Var.a();
            }
        }
        h1(androidx.lifecycle.m.ON_START);
        h1(androidx.lifecycle.m.ON_RESUME);
    }

    public final void v1(String str) {
        u2 u2Var = this.W;
        g3 pageContainer = u2Var != null ? u2Var.getPageContainer() : getRuntime() != null ? getRuntime().d0() : null;
        if (pageContainer != null) {
            long jO0 = O0();
            ia iaVar = pageContainer.f81564x;
            iaVar.getClass();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            iaVar.a(jO0, "routeInitReadyTime", Long.valueOf(System.currentTimeMillis()), false);
        }
        boolean andSet = this.f81883x1.getAndSet(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageView", "onInitReady appId:%s, url:%s, reason:%s, called:%b", getAppId(), e1(), str, Boolean.valueOf(andSet));
        if (andSet) {
            return;
        }
        p(new u5(this));
    }

    public boolean w1(View view, Runnable runnable) {
        return false;
    }

    public boolean x1(View view, Runnable runnable, long j16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public boolean y() {
        return ym5.a.b(new nb1.m[]{nb1.m.LANDSCAPE_SENSOR, nb1.m.LANDSCAPE_LOCKED, nb1.m.LANDSCAPE_LEFT, nb1.m.LANDSCAPE_RIGHT}, this.Y.getOrientationHandler().a());
    }

    public void y0() {
        o oVar = this.N;
        if (oVar == null) {
            return;
        }
        this.H.setNavResetStyleListener(oVar);
        this.H.setNavHidden(false);
        if (this.N.f81831b) {
            i1();
        }
    }

    public void y1(String str) {
    }

    public void z0(qd qdVar) {
        h21.f fVarW0 = W0();
        Objects.requireNonNull(fVarW0);
        A0(qdVar, fVarW0);
    }

    public void z1(List list, Runnable runnable, Runnable runnable2) {
        new q5(this, this, new LinkedList(list), false, runnable, runnable2).g();
    }
}
