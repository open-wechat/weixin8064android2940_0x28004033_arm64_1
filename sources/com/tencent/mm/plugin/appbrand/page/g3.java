package com.tencent.mm.plugin.appbrand.page;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.c2$$a;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import j61.o$$a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g3 extends FrameLayout {
    public static final /* synthetic */ int H = 0;
    public final qa A;
    public boolean B;
    public t4 C;
    public x4 D;
    public w4 E;
    public boolean F;
    public s4 G;

    /* renamed from: d */
    public volatile boolean f81547d;

    /* renamed from: e */
    public AppBrandRuntime f81548e;

    /* renamed from: f */
    public final String f81549f;

    /* renamed from: g */
    public boolean f81550g;

    /* renamed from: h */
    public boolean f81551h;

    /* renamed from: i */
    public o4 f81552i;

    /* renamed from: m */
    public p4 f81553m;

    /* renamed from: n */
    public final Map f81554n;

    /* renamed from: o */
    public final byte[] f81555o;

    /* renamed from: p */
    public final LinkedList f81556p;

    /* renamed from: q */
    public final LinkedList f81557q;

    /* renamed from: r */
    public final LinkedList f81558r;

    /* renamed from: s */
    public final LinkedList f81559s;

    /* renamed from: t */
    public p5 f81560t;

    /* renamed from: u */
    public p5 f81561u;

    /* renamed from: v */
    public u2 f81562v;

    /* renamed from: w */
    public od f81563w;

    /* renamed from: x */
    public final ia f81564x;

    /* renamed from: y */
    public long f81565y;

    /* renamed from: z */
    public u4 f81566z;

    public g3(Context context, AppBrandRuntime appBrandRuntime) {
        super(context);
        this.f81547d = false;
        this.f81550g = false;
        this.f81551h = false;
        this.f81554n = new HashMap();
        this.f81555o = new byte[0];
        this.f81556p = new LinkedList();
        this.f81557q = new LinkedList();
        this.f81558r = new LinkedList();
        this.f81559s = new LinkedList();
        this.f81564x = new ia();
        this.f81565y = 500L;
        this.A = new qa();
        this.B = true;
        this.D = null;
        this.E = null;
        this.F = false;
        this.G = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "AppBrandPageContainerProfile| <init> appId[%s]", appBrandRuntime.f70470m);
        this.f81548e = appBrandRuntime;
        this.f81549f = appBrandRuntime.f70470m;
        this.f81563w = new nd();
    }

    public static void f(g3 g3Var, int i16, String str, JSONObject jSONObject, eb1.k kVar) {
        g3Var.s();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jHash = Objects.hash(2, Long.valueOf(SystemClock.elapsedRealtime()));
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = str;
        objArr[2] = Integer.valueOf(jSONObject == null ? -1 : jSONObject.length());
        objArr[3] = Boolean.valueOf(kVar != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "navigateBackImpl delta:%d, scene:%s, customArgs.length:%s, interceptorCallback:%b", objArr);
        k3 k3Var = new k3(g3Var, str, i16, jSONObject, jHash);
        boolean zK0 = g3Var.k0(str, k3Var);
        if (kVar != null) {
            o$$a o__a = (o$$a) kVar;
            j61.p pVar = o__a.f277552a.f277551h;
            com.tencent.mm.plugin.appbrand.y yVar = o__a.f277553b;
            int i17 = o__a.f277554c;
            if (zK0) {
                yVar.a(i17, pVar.o("fail:navigateBack intercepted"));
            } else {
                yVar.a(i17, pVar.o("ok"));
            }
        }
        if (zK0) {
            return;
        }
        k3Var.run();
    }

    public final void A(long j16, String str, qd qdVar, boolean z16, JSONObject jSONObject) throws JSONException {
        int size;
        final u2 currentPage;
        u2 u2Var;
        u2 u2Var2;
        u2 u2Var3;
        p5 currentPageView;
        synchronized (this.f81555o) {
            size = this.f81557q.size();
            currentPage = getCurrentPage();
        }
        Object[] objArr = new Object[6];
        objArr[0] = Long.valueOf(j16);
        objArr[1] = str;
        objArr[2] = qdVar;
        objArr[3] = Integer.valueOf(size);
        objArr[4] = Boolean.valueOf(z16);
        objArr[5] = Integer.valueOf(jSONObject == null ? -1 : jSONObject.length());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "navigateToNext: routeId:%d, url:%s, type:%s), Staging Count: %d, disableAnimation %b, customArgs.size:%d", objArr);
        if (currentPage != null && currentPage.N()) {
            h21.n nVarE = getAppConfig().e();
            if (currentPage.getCurrentPageView().Q1(str)) {
                if (nVarE == null || !nVarE.a(str) || (qd.RE_LAUNCH != qdVar && qd.AUTO_RE_LAUNCH != qdVar && (currentPage instanceof x1) && nVarE.f258254f)) {
                    if (xn.a.b(new qd[]{qd.SWITCH_TAB, qd.RE_LAUNCH, qd.AUTO_RE_LAUNCH}, qdVar)) {
                        i(currentPage, null);
                    }
                    currentPage.o(j16, str, qdVar, jSONObject);
                    return;
                }
            } else if (qdVar.ordinal() == 3 && currentPage.getCurrentRenderPagesCount() > 1) {
                q4 q4VarL0 = l0(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.g3$$c
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        currentPage.p(1, null, false);
                    }
                });
                synchronized (this.f81555o) {
                    this.f81558r.push(q4VarL0);
                    this.f81559s.push(q4VarL0);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "navigateToNext: routeId:%d, redirectTo -> navigateTo", Long.valueOf(j16));
                ia iaVar = this.f81564x;
                qd qdVar2 = qd.REDIRECT_TO;
                qd qdVar3 = qd.NAVIGATE_TO;
                iaVar.f81662a.put(j16, qdVar2);
                iaVar.f81663b.put(j16, qdVar3);
                iaVar.a(j16, "routePageOpenType", qdVar2, false);
                A(j16, str, qdVar3, z16 || !rd.a(qdVar), jSONObject);
                return;
            }
        }
        u2 u2Var4 = (u2) je.g.a("AppBrandPageContainerProfile| createPage", new m3(this, str, qdVar));
        Objects.requireNonNull(u2Var4);
        synchronized (this.f81555o) {
            u2Var = (u2) this.f81556p.peekFirst();
        }
        if (u2Var4.getContentView() == null) {
            u2Var4.setInitialUrl(str);
            u2Var4.B();
        }
        boolean[] zArr = {false};
        if (qd.APP_LAUNCH == qdVar) {
            u2Var4.getCurrentPageView().Z = true;
        } else if (getRuntime() != null && getRuntime().f70497z1) {
            nh5.a.c(null, u2Var4.getCurrentPageView().Z);
        }
        boolean z17 = z16 | (!rd.a(qdVar));
        w4 w4VarH = H(u2Var, u2Var4, qdVar, str, !z17);
        if (f0(qdVar)) {
            u2Var4.t(j16, qdVar, w4VarH, jSONObject);
            zArr[0] = true;
        }
        ViewGroup viewGroup = (ViewGroup) u2Var4.getParent();
        if (viewGroup != null) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandPageContainer", new Throwable(), "page already has a parent", new Object[0]);
            u2Var2 = u2Var4;
            viewGroup.removeView(u2Var2);
        } else {
            u2Var2 = u2Var4;
        }
        addView(u2Var2, 0);
        u2 u2Var5 = u2Var2;
        n3 n3Var = new n3(this, qdVar, u2Var, u2Var2, j16);
        n3Var.f81807e = z17;
        synchronized (this.f81555o) {
            try {
                this.f81557q.push(u2Var5);
                this.f81558r.push(n3Var);
                if (this.f81556p.size() == 0) {
                    postDelayed(n3Var, 5000L);
                } else if (qdVar == qd.AUTO_RE_LAUNCH) {
                    postOnAnimation(n3Var);
                } else {
                    postDelayed(n3Var, this.f81565y);
                }
                if ((!(qdVar == qd.REDIRECT_TO || qdVar == qd.REWRITE_ROUTE || qdVar == qd.SWITCH_TAB || qdVar == qd.RE_LAUNCH || qdVar == qd.AUTO_RE_LAUNCH) && !xn.a.b(new qd[]{qd.SWITCH_TAB, qd.RE_LAUNCH, qd.AUTO_RE_LAUNCH}, qdVar)) || (u2Var3 = (u2) this.f81556p.peekFirst()) == null || u2Var3 == u2Var5) {
                    u2Var3 = null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "navigateToNext mStagingStack push done, appId[%s] url[%s] type[%s]", getAppId(), str, qdVar);
            } catch (Throwable th6) {
                throw th6;
            }
        }
        if (u2Var3 != null && (currentPageView = u2Var3.getCurrentPageView()) != null) {
            currentPageView.k0();
        }
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        u2Var5.getCurrentPageView().h0(new o3(this, SystemClock.elapsedRealtime(), qdVar, str, u2Var5, n3Var));
        u2Var5.C(j16, str, qdVar);
        I(u2Var5, qdVar);
        if (zArr[0]) {
            return;
        }
        u2Var5.t(j16, qdVar, w4VarH, jSONObject);
    }

    public void B() {
        boolean z16;
        u2 currentPage = getCurrentPage();
        if (currentPage == null || currentPage.getCurrentPageView().o1()) {
            return;
        }
        synchronized (this.f81555o) {
            z16 = !this.f81557q.isEmpty();
        }
        if (z16 || currentPage.getTag(R.id.yo) != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "onBackPressed, has navigating pages, skip", null);
        } else {
            d0(new n4(this, "scene_back_key_pressed"));
        }
    }

    public void C() {
        u2 u2Var;
        synchronized (this.f81555o) {
            u2Var = (u2) this.f81556p.peekFirst();
        }
        if (u2Var == null || u2Var.I) {
            return;
        }
        u2Var.I = true;
        u2Var.E();
    }

    public void D() {
    }

    public void E() {
        u2 u2Var;
        synchronized (this.f81555o) {
            u2Var = (u2) this.f81556p.peekFirst();
        }
        if (u2Var == null) {
            return;
        }
        if (u2Var.I) {
            u2Var.I = false;
            u2Var.f82029J = false;
            u2Var.G();
        }
        if (this.f81550g) {
            getAppId();
            u2Var.getCurrentPageView().e1();
            u2Var.getCurrentPageView().G.setActuallyVisible(true);
        }
    }

    public w4 F(u2 u2Var, u2 u2Var2) {
        Objects.requireNonNull(u2Var2);
        Object[] objArr = new Object[4];
        objArr[0] = getAppId();
        objArr[1] = u2Var == null ? null : ue.a0.a(u2Var.getCurrentUrl());
        objArr[2] = ue.a0.a(u2Var2.getCurrentUrl());
        objArr[3] = Boolean.valueOf(this.f81550g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "onNavigateBack, appId[%s] out[%s], in[%s], mActuallyVisible[%b]", objArr);
        if (this.f81550g) {
            u2Var2.getCurrentPageView().G.setActuallyVisible(true);
        }
        if (u2Var != null) {
            u2Var.z();
        }
        cb1.v vVar = getRuntime().f70493y;
        p5 currentPageView = u2Var2.getCurrentPageView();
        qd qdVar = qd.NAVIGATE_BACK;
        vVar.f(currentPageView, qdVar);
        b0(u2Var2.getCurrentPageView());
        o(qdVar, u2Var, u2Var2);
        return this.E;
    }

    public void G(u2 u2Var, u2 u2Var2, qd qdVar) {
        Object[] objArr = new Object[5];
        objArr[0] = getAppId();
        objArr[1] = u2Var == null ? null : ue.a0.a(u2Var.getCurrentUrl());
        objArr[2] = ue.a0.a(u2Var2.getCurrentUrl());
        objArr[3] = Boolean.valueOf(this.f81550g);
        objArr[4] = qdVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "onNavigateEnd, appId[%s] out[%s], in[%s], mActuallyVisible[%b], type[%s]", objArr);
        if (this.f81550g) {
            u2Var2.getCurrentPageView().G.setActuallyVisible(true);
        }
        if (qd.APP_LAUNCH != qdVar) {
            getRuntime().f70493y.f(u2Var2.getCurrentPageView(), qdVar);
        }
        if (g0(u2Var2)) {
            u2Var2.getCurrentPageView().y0();
        }
        b0(u2Var2.getCurrentPageView());
    }

    public w4 H(u2 u2Var, u2 u2Var2, qd qdVar, String str, boolean z16) {
        Object[] objArr = new Object[5];
        objArr[0] = getAppId();
        objArr[1] = u2Var == null ? null : ue.a0.a(u2Var.getCurrentUrl());
        objArr[2] = ue.a0.a(str);
        objArr[3] = Boolean.valueOf(this.f81550g);
        objArr[4] = qdVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "onNavigateStart, appId[%s] out[%s], in[%s], mActuallyVisible[%b], type[%s]", objArr);
        if (u2Var != null) {
            u2Var.z();
        }
        o(qdVar, u2Var, u2Var2);
        if (qd.APP_LAUNCH == qdVar) {
            getRuntime().f70493y.f(u2Var2.getCurrentPageView(), qdVar);
            b0(u2Var2.getCurrentPageView());
        }
        if (u2Var != null && u2Var.getCurrentPageView() != null && u2Var.getCurrentPageView().V != null) {
            u2Var.getCurrentPageView().V.b(false);
        }
        if (u2Var != null && u2Var.getCurrentPageView() != null && u2Var.getCurrentPageView().Q0() != null && u2Var.getCurrentPageView().Q0().c()) {
            u2Var.getCurrentPageView().Q0().g();
        }
        return this.E;
    }

    public void I(u2 u2Var, qd qdVar) {
    }

    public final void J() {
        if (this.f81548e != null && this.B) {
            t4 t4Var = this.C;
            if (t4Var != null) {
                com.tencent.mm.plugin.appbrand.c2 c2Var = ((c2$$a) t4Var).f72606a;
                AppBrandRuntime appBrandRuntime = c2Var.f72605d;
                String str = appBrandRuntime.f70470m;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "AppBrandRuntimeProfile|appId:%s, launch -> ready, cost %d", str, Long.valueOf(SystemClock.elapsedRealtime() - appBrandRuntime.f70477q1));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "AppBrandRuntimeProfile|appId:%s, initRuntimeImpl -> ready, cost %d", appBrandRuntime.f70470m, Long.valueOf(SystemClock.elapsedRealtime() - appBrandRuntime.f70479r1));
                appBrandRuntime.e1(new com.tencent.mm.plugin.appbrand.g2(appBrandRuntime));
                AppBrandRuntime.i(c2Var.f72605d, null);
            }
            O();
            this.B = false;
        }
    }

    public void K(qd qdVar, u2 u2Var, u2 u2Var2) {
    }

    public void L(qd qdVar, u2 u2Var, u2 u2Var2) {
        View contentView;
        if (u2Var == u2Var2 || u2Var == null || (contentView = u2Var.getContentView()) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "fixAccessibilityPageSwitchIssueOnEnd, " + u2Var.getCurrentUrl(), null);
        contentView.setImportantForAccessibility(4);
    }

    public void M(qd qdVar, u2 u2Var, u2 u2Var2, float f16) {
    }

    public void N(qd qdVar, u2 u2Var, u2 u2Var2) {
        View contentView;
        if (u2Var == u2Var2 || u2Var2 == null || (contentView = u2Var2.getContentView()) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "fixAccessibilityPageSwitchIssueOnStart, " + u2Var2.getCurrentUrl(), null);
        contentView.setImportantForAccessibility(1);
    }

    public void O() {
    }

    public final void P(String str) {
        p5 p5Var;
        if (!com.tencent.mm.sdk.platformtools.x3.e()) {
            getRuntime().g1(new v3(this, str));
            return;
        }
        if (this.f81547d) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "preloadNext, destroyed, appId:%s, reason:%s", getAppId(), str);
            return;
        }
        if (!this.f81550g) {
            this.f81551h = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "preloadNext, deferred, appId:%s, reason:%s", getAppId(), str);
            return;
        }
        this.f81551h = false;
        o4 o4Var = this.f81552i;
        if (o4Var != null && o4Var.e(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "preloadNext, intercepted, appId:%s, reason:%s", getAppId(), str);
            return;
        }
        if (this.f81560t != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "preloadNext, already preloaded, appId:%s, reason:%s", getAppId(), str);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        o4 o4Var2 = this.f81552i;
        if (o4Var2 == null || (p5Var = o4Var2.a(this, "preload")) == null) {
            p5Var = null;
        }
        if (p5Var == null) {
            p5Var = new p5(null);
        }
        p5Var.X = getDecorWidgetFactory();
        p5Var.j1(getContext(), this.f81548e);
        p5Var.p0();
        addView(p5Var.F, 0);
        this.f81560t = p5Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "preloadNextPageView: appId:%s, cost:%d, reason:%s", getAppId(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), str);
    }

    public boolean Q(boolean z16) {
        p5 p5Var;
        if (!com.tencent.mm.sdk.platformtools.x3.e()) {
            getRuntime().g1(new w3(this, z16));
            return true;
        }
        if (this.f81561u != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "preloadNextSkylineView, already preloaded, appId:%s", getAppId());
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        o4 o4Var = this.f81552i;
        if (o4Var == null || (p5Var = o4Var.a(this, "preload_skyline")) == null) {
            p5Var = null;
        }
        if (p5Var == null) {
            p5Var = new p5(null);
        }
        p5Var.X = getDecorWidgetFactory();
        p5Var.j1(getContext(), this.f81548e);
        p5Var.p0();
        addView(p5Var.F, 0);
        this.f81561u = p5Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "preloadNextPageView: appId:%s, cost:%d isCreateFlutterEngine:%b", getAppId(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Boolean.valueOf(z16));
        return true;
    }

    public final void R(qd qdVar, u2 u2Var, u2 u2Var2, v4 v4Var) {
        Objects.toString(v4Var);
        Object obj = v4Var.f82062a;
        if (obj instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) obj;
            valueAnimator.addListener(new b4(this, qdVar, u2Var, u2Var2));
            valueAnimator.addUpdateListener(new c4(this, qdVar, u2Var, u2Var2));
        } else {
            if (!(obj instanceof Animation)) {
                m(qdVar, u2Var, u2Var2);
                return;
            }
            Animation animation = (Animation) obj;
            Choreographer.getInstance().postFrameCallback(new d4(this, SystemClock.elapsedRealtime(), animation.getDuration(), qdVar, u2Var, u2Var2, animation));
        }
    }

    public int S() {
        return 0;
    }

    public int T() {
        return 0;
    }

    public Object U(u2 u2Var) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(u2Var, "translationX", -(u2Var.getWidth() * 0.25f), 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        return objectAnimatorOfFloat;
    }

    public Object V(u2 u2Var) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(u2Var, "translationX", 0.0f, u2Var.getWidth());
        objectAnimatorOfFloat.setDuration(250L);
        return objectAnimatorOfFloat;
    }

    public Object W(u2 u2Var) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(u2Var, "translationX", u2Var.getWidth(), 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        return objectAnimatorOfFloat;
    }

    public Object X(u2 u2Var) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(u2Var, "translationX", 0.0f, -(u2Var.getWidth() * 0.25f));
        objectAnimatorOfFloat.setDuration(250L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(u2Var, "translationX", 0.0f);
        objectAnimatorOfFloat2.setDuration(0L);
        new AnimatorSet().playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return objectAnimatorOfFloat;
    }

    public int Y(u2 u2Var) {
        return 0;
    }

    public void Z(eb1.n nVar, eb1.j jVar) {
        if (jVar == null || nVar == null) {
            return;
        }
        synchronized (this.f81554n) {
            ((HashMap) this.f81554n).put(nVar, jVar);
        }
    }

    public final void a0(u2 u2Var) {
        x4 x4Var = this.D;
        if (x4Var != null) {
            com.tencent.mm.plugin.appbrand.pip.o0 o0Var = ((com.tencent.mm.plugin.appbrand.pip.p) x4Var).f82448a;
            com.tencent.mm.sdk.platformtools.m2.j(o0Var.f82422a, "onPageDestroy, page: " + com.tencent.mm.plugin.appbrand.pip.o0.k(u2Var), null);
            boolean z16 = u2Var.U;
            String str = o0Var.f82422a;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "onPageDestroy, " + com.tencent.mm.plugin.appbrand.pip.o0.k(u2Var) + " is PipVideoRelated", null);
            } else {
                p5 currentPageView = u2Var.getCurrentPageView();
                com.tencent.mm.sdk.platformtools.m2.j(str, "onPageDestroy, remove " + currentPageView + " from mPageView2PageScopedPipInfoMap", null);
                ((ConcurrentHashMap) o0Var.f82429h).remove(Integer.valueOf(currentPageView.hashCode()));
            }
            u2 u2Var2 = o0Var.f82435n;
            if (u2Var2 != null && u2Var == u2Var2) {
                o0Var.f82436o = false;
                o0Var.f82425d.setPipVideoRelatedPage(u2Var2);
            }
        }
        u2Var.setVisibility(8);
        if (!u2Var.I) {
            u2Var.I = true;
            u2Var.E();
        }
        if (!u2Var.U) {
            u2Var.F();
        }
        removeView(u2Var);
        if (!u2Var.U) {
            u2Var.k();
            u2Var.G = null;
        }
        if (getRuntime() == null || getRuntime().U() == null) {
            return;
        }
        Activity activityU = getRuntime().U();
        LinkedList linkedList = com.tencent.mm.plugin.appbrand.widget.input.g1.f86191u;
        if (((com.tencent.mm.plugin.appbrand.widget.input.g1) activityU.findViewById(R.id.a0o)) != null) {
            ((com.tencent.mm.plugin.appbrand.widget.input.g1) getRuntime().U().findViewById(R.id.a0o)).requestLayout();
        }
    }

    public final void b0(p5 p5Var) {
        if (getRuntime().f70485u1 == null) {
            return;
        }
        z zVar = getRuntime().f70485u1;
        nb1.k kVarQ0 = p5Var.Q0();
        zVar.f81398h = kVarQ0;
        kVarQ0.d(new s9(zVar));
        getRuntime().f70485u1.v(new f4(this, p5Var));
    }

    public final boolean c0(int i16, String str, String str2) throws JSONException {
        u2 u2VarQ;
        p5 currentPageView;
        int i17;
        if (i16 == 0) {
            u2VarQ = getCurrentPage();
            if (u2VarQ == null || (currentPageView = getCurrentPage().getCurrentPageView()) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "rewriteRoute invalid page appId:%s, url:%s", getAppId(), str);
                return false;
            }
        } else {
            u2VarQ = q(i16, false);
            if (u2VarQ == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "rewriteRoute invalid page appId:%s, webviewId:%d, url:%s", getAppId(), Integer.valueOf(i16), str);
                return false;
            }
            p5 p5VarW = u2VarQ.w(i16, false);
            if (p5VarW == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "rewriteRoute invalid page appId:%s, webviewId:%d, url:%s", getAppId(), Integer.valueOf(i16), str);
                return false;
            }
            currentPageView = p5VarW;
        }
        boolean z16 = u2VarQ instanceof x1;
        boolean zA = getAppConfig().e().a(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "rewriteRoute openType:%s currentIsMultiPage:%b targetIsMultiPage:%b", str2, Boolean.valueOf(z16), Boolean.valueOf(zA));
        boolean z17 = "appLaunch".equals(str2) || "reLaunch".equals(str2) || "autoReLaunch".equals(str2);
        if (currentPageView.P1() || currentPageView.Q1(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "skyline not support, rewriteRoute fail", null);
            return false;
        }
        if (z16) {
            if (zA) {
                JSONObject jSONObject = new JSONObject();
                if (!((x1) u2VarQ).y(str)) {
                    try {
                        jSONObject.put(u6.f82035c, i16);
                    } catch (JSONException unused) {
                    }
                }
                d0(new l4(this, str, jSONObject));
                return true;
            }
            if (!z17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "rewriteRoute not support, tab2single fail", null);
                return false;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(u6.f82035c, i16);
            } catch (JSONException unused2) {
            }
            d0(new j4(this, str, jSONObject2));
            return true;
        }
        if (zA) {
            if (!z17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "rewriteRoute not support, single2tab fail", null);
                return false;
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put(u6.f82035c, i16);
            } catch (JSONException unused3) {
            }
            d0(new j4(this, str, jSONObject3));
            return true;
        }
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jHash = Objects.hash(4, Long.valueOf(SystemClock.elapsedRealtime()));
        if (currentPageView.P1() || currentPageView.Q1(str)) {
            throw new UnsupportedOperationException();
        }
        synchronized (currentPageView.f81877s1) {
            currentPageView.f81879u1 = new int[0];
            currentPageView.getComponentId();
        }
        synchronized (currentPageView.f81877s1) {
            currentPageView.getComponentId();
            i17 = currentPageView.f81878t1[0];
        }
        int componentId = currentPageView.getComponentId();
        currentPageView.e("webviewIdChanged", String.format(Locale.ENGLISH, "{webviewId: %d}", Integer.valueOf(componentId)), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageView", "rewriteRoute --START-- appId:%s, url[%s]->[%s], componentId[%d]->[%d]", currentPageView.getAppId(), currentPageView.e1(), str, Integer.valueOf(i17), Integer.valueOf(componentId));
        currentPageView.N1(false);
        currentPageView.W.L(jHash, str);
        u2 u2Var = currentPageView.W;
        qd qdVar = qd.REWRITE_ROUTE;
        u2Var.t(jHash, qdVar, null, null);
        currentPageView.W.u(jHash, qdVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageView", "rewriteRoute --END-- appId:%s, rewrittenURL:%s, rewrittenComponentId:%d", currentPageView.getAppId(), str, Integer.valueOf(currentPageView.getComponentId()));
        return true;
    }

    public final void d0(Runnable runnable) {
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        AppBrandRuntime appBrandRuntime = this.f81548e;
        if (appBrandRuntime == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "runOnUiThread but mRuntime==NULL, appId:%s, stack:%s", getAppId(), Log.getStackTraceString(new Throwable()));
        } else {
            appBrandRuntime.g1(runnable);
        }
    }

    public final void e0(p5 p5Var) {
        boolean z16;
        if (!com.tencent.mm.sdk.platformtools.x3.e()) {
            getRuntime().g1(new u3(this, p5Var));
            return;
        }
        qa qaVar = this.A;
        qaVar.getClass();
        boolean z17 = true;
        if (p5Var != null && qaVar.indexOfKey(p5Var.getComponentId()) < 0) {
            qaVar.put(p5Var.getComponentId(), p5Var.getComponentId());
            z16 = true;
        } else {
            z16 = false;
        }
        if (!z16 || p5Var.W == null) {
            return;
        }
        synchronized (this.f81555o) {
            if (this.f81557q.contains(p5Var.W)) {
                z17 = false;
            }
        }
        if (z17) {
            k(p5Var);
        }
    }

    public boolean f0(qd qdVar) {
        return false;
    }

    public final void g(u2 u2Var) {
        u2Var.clearAnimation();
        Object tag = u2Var.getTag(R.id.yo);
        if (tag instanceof Animator) {
            Animator animator = (Animator) tag;
            animator.cancel();
            animator.removeAllListeners();
            u2Var.setIsAnimating(false);
            return;
        }
        if (tag instanceof Animation) {
            Animation animation = (Animation) tag;
            animation.setAnimationListener(null);
            animation.cancel();
            u2Var.setIsAnimating(false);
        }
    }

    public boolean g0(u2 u2Var) {
        p5 currentPageView = u2Var.getCurrentPageView();
        if (currentPageView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageContainer", "shouldShowActionBarHomeButton, appId:%s, page:%s, get NULL PageView", getAppId(), u2Var.getCurrentUrl());
            return false;
        }
        String currentUrl = u2Var.getCurrentUrl();
        if (getRuntime() == null || getRuntime().P() == null) {
            return false;
        }
        boolean z16 = !currentUrl.startsWith(getRuntime().P().b());
        boolean[] zArr = new boolean[3];
        zArr[0] = (getPageCount() == 1 && z16) || (currentPageView.W0() != null && currentPageView.W0().f258332q && getPageCount() != 1 && z16);
        rd1.b bVar = currentPageView.H;
        zArr[1] = (bVar == null || bVar.f344380w) ? false : true;
        zArr[2] = !(u2Var instanceof x1);
        for (int i16 = 0; i16 < 3; i16++) {
            if (!zArr[i16]) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "[%s,%s]->shouldShowActionBarHomeButton: test fail cause #[%d] condition,", u2Var.getAppId(), u2Var.getCurrentUrl(), Integer.valueOf(i16));
                return false;
            }
        }
        return true;
    }

    public final int getActualPageStackSize() {
        int size;
        synchronized (this.f81555o) {
            size = this.f81556p.size();
        }
        return size;
    }

    public final h21.r getAppConfig() {
        return this.f81548e.P();
    }

    public String getAppId() {
        return this.f81549f;
    }

    public u2 getCurrentPage() {
        synchronized (this.f81555o) {
            try {
                if (this.f81557q.isEmpty()) {
                    u2 u2Var = (u2) this.f81556p.peekFirst();
                    AppBrandRuntime appBrandRuntime = this.f81548e;
                    if (appBrandRuntime != null) {
                        boolean z16 = appBrandRuntime.o1() && !this.f81548e.o0();
                        if (u2Var == null && !z16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageContainer", "getCurrentPage returns NULL, appId[%s] mStagingStack.size[%d] mPageStack.size[%d] stack:%s", getAppId(), Integer.valueOf(this.f81557q.size()), Integer.valueOf(this.f81556p.size()), Log.getStackTraceString(new Throwable()));
                        }
                    }
                    return u2Var;
                }
                u2 u2Var2 = (u2) this.f81557q.getFirst();
                AppBrandRuntime appBrandRuntime2 = this.f81548e;
                if (appBrandRuntime2 != null) {
                    boolean z17 = appBrandRuntime2.o1() && !this.f81548e.o0();
                    if (u2Var2 == null && !z17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageContainer", "getCurrentPage returns NULL, appId[%s] mStagingStack.size[%d] mPageStack.size[%d] stack:%s", getAppId(), Integer.valueOf(this.f81557q.size()), Integer.valueOf(this.f81556p.size()), Log.getStackTraceString(new Throwable()));
                    }
                }
                return u2Var2;
            } catch (Throwable th6) {
                AppBrandRuntime appBrandRuntime3 = this.f81548e;
                if (appBrandRuntime3 != null) {
                    if (!(appBrandRuntime3.o1() && !this.f81548e.o0())) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageContainer", "getCurrentPage returns NULL, appId[%s] mStagingStack.size[%d] mPageStack.size[%d] stack:%s", getAppId(), Integer.valueOf(this.f81557q.size()), Integer.valueOf(this.f81556p.size()), Log.getStackTraceString(new Throwable()));
                    }
                }
                throw th6;
            }
        }
    }

    public String getCurrentUrl() {
        u2 currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.getCurrentUrl();
        }
        return null;
    }

    public od getDecorWidgetFactory() {
        return this.f81563w;
    }

    public List<eb1.j> getNavigateBackInterceptorChain() {
        synchronized (this.f81554n) {
            if (((HashMap) this.f81554n).size() != 0 && getCurrentPage() != null) {
                ArrayList arrayList = new ArrayList(((HashMap) this.f81554n).values());
                Collections.sort(arrayList, new r3(this));
                return arrayList;
            }
            return null;
        }
    }

    public final int getPageCount() {
        int size;
        synchronized (this.f81555o) {
            size = this.f81556p.size() + this.f81557q.size();
        }
        return size;
    }

    public final p5 getPageView() {
        if (this.f81547d) {
            return null;
        }
        boolean z16 = this.f81548e.f70497z1;
        u2 currentPage = getCurrentPage();
        if (currentPage == null) {
            if (!z16) {
                return null;
            }
            nh5.a.h("getPageView() assert by NULL page, appId=" + getAppId());
            throw null;
        }
        p5 currentPageView = currentPage.getCurrentPageView();
        if (currentPageView != null || !z16) {
            return currentPageView;
        }
        nh5.a.h("getPageView() assert by NULL pv, appId=" + getAppId());
        throw null;
    }

    public final List<p5> getPreloadedPageView() {
        LinkedList linkedList = new LinkedList();
        p5 p5Var = this.f81560t;
        if (p5Var != null) {
            linkedList.add(p5Var);
        }
        p5 p5Var2 = this.f81561u;
        if (p5Var2 != null) {
            linkedList.add(p5Var2);
        }
        return linkedList;
    }

    public final int getRenderPagesCount() {
        int iN0;
        synchronized (this.f81555o) {
            Iterator it = this.f81556p.iterator();
            iN0 = 0;
            while (it.hasNext()) {
                iN0 += ((u2) it.next()).getCurrentPageView().N0();
            }
            Iterator it5 = this.f81557q.iterator();
            while (it5.hasNext()) {
                iN0 += ((u2) it5.next()).getCurrentPageView().N0();
            }
        }
        return iN0;
    }

    public AppBrandRuntime getRuntime() {
        return this.f81548e;
    }

    public void h() {
        this.f81547d = true;
        D();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        synchronized (this.f81555o) {
            linkedList.addAll(this.f81556p);
            linkedList.addAll(this.f81557q);
            this.f81556p.clear();
            this.f81557q.clear();
            linkedList2.addAll(this.f81558r);
            linkedList2.addAll(this.f81559s);
            this.f81558r.clear();
            this.f81559s.clear();
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            u2 u2Var = (u2) it.next();
            if (!u2Var.I) {
                u2Var.I = true;
                u2Var.E();
            }
            u2Var.F();
            u2Var.k();
            u2Var.G = null;
            g(u2Var);
        }
        linkedList.clear();
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            removeCallbacks((q4) it5.next());
        }
        linkedList2.clear();
        p5 p5Var = this.f81560t;
        if (p5Var != null) {
            try {
                p5Var.s1();
            } catch (Exception unused) {
            }
            try {
                this.f81560t.F();
            } catch (Exception unused2) {
            }
        }
        p5 p5Var2 = this.f81561u;
        if (p5Var2 != null) {
            try {
                p5Var2.s1();
            } catch (Exception unused3) {
            }
            try {
                this.f81561u.F();
            } catch (Exception unused4) {
            }
        }
        removeAllViews();
        this.C = null;
        this.f81548e = null;
        this.D = null;
        ia iaVar = this.f81564x;
        iaVar.f81662a.clear();
        iaVar.f81663b.clear();
        iaVar.f81664c.clear();
    }

    public Iterator h0(boolean z16) {
        LinkedList linkedList = new LinkedList();
        synchronized (this.f81555o) {
            if (z16) {
                linkedList.addAll(this.f81557q);
                linkedList.addAll(this.f81556p);
            } else {
                linkedList.addAll(this.f81556p);
            }
        }
        return new e4(this, linkedList);
    }

    public final void i(u2 u2Var, u2 u2Var2) {
        LinkedList<u2> linkedList = new LinkedList();
        synchronized (this.f81555o) {
            Iterator it = this.f81556p.iterator();
            boolean z16 = false;
            while (it.hasNext()) {
                u2 u2Var3 = (u2) it.next();
                if (u2Var3 == u2Var) {
                    z16 = true;
                } else {
                    if (u2Var3 == u2Var2) {
                        break;
                    }
                    if (z16) {
                        linkedList.add(u2Var3);
                        it.remove();
                        this.f81557q.remove(u2Var3);
                    }
                }
            }
        }
        for (u2 u2Var4 : linkedList) {
            g(u2Var4);
            a0(u2Var4);
        }
    }

    public final Object i0(u2 u2Var, Object obj, Runnable runnable) {
        if (obj instanceof Animator) {
            Animator animator = (Animator) obj;
            g(u2Var);
            u2Var.setTag(R.id.yo, animator);
            animator.addListener(new y3(this, u2Var, runnable));
            animator.start();
        } else if (obj instanceof Animation) {
            Animation animation = (Animation) obj;
            animation.setAnimationListener(new a4(this, runnable, u2Var));
            g(u2Var);
            u2Var.setTag(R.id.yo, animation);
            u2Var.startAnimation(animation);
        } else {
            if (obj != null) {
                throw new IllegalArgumentException("Page animation should be Animator or Animation");
            }
            if (runnable != null) {
                runnable.run();
            }
        }
        u2Var.setIsAnimating(true);
        return obj;
    }

    public final u2 j(String str, qd qdVar) {
        int size;
        boolean zA = true;
        if (qdVar != qd.SWITCH_TAB) {
            if (qdVar == qd.RE_LAUNCH || qdVar == qd.AUTO_RE_LAUNCH) {
                zA = this.f81548e.P().e().a(str);
            } else {
                synchronized (this.f81555o) {
                    size = (this.f81556p.size() + 1) - (qdVar == qd.REDIRECT_TO || qdVar == qd.REWRITE_ROUTE ? 1 : 0);
                }
                if (!this.f81548e.P().e().a(str) || size != 1) {
                    zA = false;
                }
            }
        }
        return zA ? new x1(getContext(), this) : new l8(getContext(), this);
    }

    public final void j0(final long j16, final u2 u2Var, final u2 u2Var2, final qd qdVar, w4 w4Var) throws JSONException {
        Object obj;
        synchronized (this.f81555o) {
            this.f81556p.remove(u2Var2);
            this.f81557q.remove(u2Var2);
        }
        boolean z16 = !u2Var2.R;
        g(u2Var2);
        Object objU = null;
        if (z16) {
            q4 q4VarL0 = l0(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.g3$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81567d.a0(u2Var2);
                }
            });
            Object objV = V(u2Var2);
            i0(u2Var2, objV, q4VarL0);
            obj = objV;
        } else {
            a0(u2Var2);
            obj = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "switchPageClear, in: %s out: %s", u2Var.getCurrentUrl(), u2Var2.getCurrentUrl());
        u2Var.t(j16, qdVar, w4Var, null);
        if (u2Var.I) {
            u2Var.I = false;
            u2Var.f82029J = false;
            u2Var.G();
        }
        g(u2Var);
        if (z16) {
            q4 q4VarL02 = l0(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.g3$$b
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    u2Var.u(j16, qdVar);
                }
            });
            objU = U(u2Var);
            i0(u2Var, objU, q4VarL02);
        } else {
            u2Var.u(j16, qdVar);
        }
        R(qdVar, u2Var2, u2Var, new v4(objU, obj));
    }

    public void k(p5 p5Var) {
        AppBrandRuntime runtime;
        int iIndexOfKey;
        qa qaVar = this.A;
        qaVar.getClass();
        boolean z16 = false;
        if (p5Var != null && (iIndexOfKey = qaVar.indexOfKey(p5Var.getComponentId())) >= 0) {
            qaVar.removeAt(iIndexOfKey);
            z16 = true;
        }
        if (!z16 || (runtime = getRuntime()) == null) {
            return;
        }
        runtime.h1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.g3$$d
            @Override // java.lang.Runnable
            public final void run() {
                this.f81573d.P(j61.n.NAME);
            }
        }, 200L);
    }

    public boolean k0(String str, Runnable runnable) {
        List<eb1.j> navigateBackInterceptorChain = getNavigateBackInterceptorChain();
        boolean zB = false;
        if (navigateBackInterceptorChain == null) {
            return false;
        }
        Iterator<eb1.j> it = navigateBackInterceptorChain.iterator();
        while (it.hasNext() && !(zB = it.next().b(getRuntime(), str, runnable))) {
        }
        return zB;
    }

    public void l(qd qdVar, u2 u2Var, u2 u2Var2) {
        boolean z16;
        com.tencent.mm.plugin.appbrand.pip.i iVar;
        com.tencent.mm.plugin.appbrand.pip.c cVar;
        o(qdVar, u2Var, u2Var2);
        K(qdVar, u2Var, u2Var2);
        s4 s4Var = this.G;
        if (s4Var != null) {
            com.tencent.mm.plugin.appbrand.pip.r rVar = (com.tencent.mm.plugin.appbrand.pip.r) s4Var;
            rVar.getClass();
            String strK = com.tencent.mm.plugin.appbrand.pip.o0.k(u2Var);
            String strK2 = com.tencent.mm.plugin.appbrand.pip.o0.k(u2Var2);
            com.tencent.mm.sdk.platformtools.m2.j(rVar.f82453b.f82422a, "onPageSwitchCancel, type: %s, oldPage: %s, newPage: %s", qdVar, strK, strK2);
            com.tencent.mm.plugin.appbrand.pip.o0 o0Var = rVar.f82453b;
            boolean z17 = o0Var.f82442u;
            if (z17 && o0Var.f82435n != null && o0Var.f82427f != null) {
                o0Var.f82441t = null;
                com.tencent.mm.sdk.platformtools.m2.j(rVar.f82453b.f82422a, "onPageSwitchCancel, mPipVideoTargetPageViewId about null", null);
                com.tencent.mm.plugin.appbrand.pip.o0 o0Var2 = rVar.f82453b;
                if (u2Var == o0Var2.f82435n && o0Var2.m(true)) {
                    com.tencent.mm.plugin.appbrand.pip.o0 o0Var3 = rVar.f82453b;
                    com.tencent.mm.plugin.appbrand.pip.k kVar = o0Var3.C;
                    if (kVar != null && (cVar = o0Var3.f82437p) != null) {
                        ((com.tencent.mm.plugin.appbrand.pip.p0) kVar).b(cVar.f82341i, com.tencent.mm.plugin.appbrand.pip.n.OTHERS);
                    }
                    rVar.f82453b.a("onPageSwitchCancel");
                    rVar.f82453b.e(false, false);
                    z16 = true;
                } else {
                    z16 = false;
                }
                com.tencent.mm.plugin.appbrand.pip.o0 o0Var4 = rVar.f82453b;
                if (o0Var4.f82443v && (iVar = o0Var4.f82432k) != null) {
                    iVar.c();
                }
                com.tencent.mm.plugin.appbrand.pip.o0 o0Var5 = rVar.f82453b;
                o0Var5.f82442u = false;
                o0Var5.f82443v = false;
                o0Var5.f82427f.f(!z16);
            } else if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j(o0Var.f82422a, "onPageSwitchCancel, isTransfering but mPipVideoRelatedPage or mPipContainerView is null", null);
            } else if (u2Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s(o0Var.f82422a, "onPageSwitchCancel, oldPage is null", null);
            } else {
                o0Var.f82441t = Integer.valueOf(u2Var.getCurrentPageView().hashCode());
                com.tencent.mm.plugin.appbrand.pip.o0 o0Var6 = rVar.f82453b;
                com.tencent.mm.sdk.platformtools.m2.j(o0Var6.f82422a, "onPageSwitchCancel, mPipVideoTargetPageViewId: %d(%s)", o0Var6.f82441t, strK2);
            }
        }
        this.F = false;
    }

    public final q4 l0(Runnable runnable) {
        g4 g4Var = new g4(this, runnable);
        synchronized (this.f81555o) {
            this.f81558r.push(g4Var);
        }
        return g4Var;
    }

    public final void m(qd qdVar, u2 u2Var, u2 u2Var2) {
        com.tencent.mm.plugin.appbrand.pip.i iVar;
        p5 currentPageView;
        o(qdVar, u2Var, u2Var2);
        L(qdVar, u2Var, u2Var2);
        s4 s4Var = this.G;
        if (s4Var != null) {
            com.tencent.mm.plugin.appbrand.pip.r rVar = (com.tencent.mm.plugin.appbrand.pip.r) s4Var;
            com.tencent.mm.sdk.platformtools.m2.j(rVar.f82453b.f82422a, "onPageSwitchEnd, pageOpenType: %s, oldPage: %s, page: %s", qdVar, com.tencent.mm.plugin.appbrand.pip.o0.k(u2Var), com.tencent.mm.plugin.appbrand.pip.o0.k(u2Var2));
            if (u2Var != null && (currentPageView = u2Var.getCurrentPageView()) != null) {
                com.tencent.mm.plugin.appbrand.pip.d dVar = (com.tencent.mm.plugin.appbrand.pip.d) ((ConcurrentHashMap) rVar.f82453b.f82429h).get(Integer.valueOf(currentPageView.hashCode()));
                if (dVar != null && qd.NAVIGATE_BACK == qdVar && u2Var != rVar.f82453b.f82435n) {
                    com.tencent.mm.sdk.platformtools.m2.j(dVar.f82343a, "markCurPageDestroy", null);
                    synchronized (dVar.f82347e) {
                        dVar.f82348f.clear();
                        dVar.f82349g.clear();
                        dVar.f82350h.clear();
                    }
                    ((ConcurrentHashMap) dVar.f82351i).clear();
                }
            }
            com.tencent.mm.plugin.appbrand.pip.o0 o0Var = rVar.f82453b;
            if (o0Var.f82442u && o0Var.f82443v) {
                com.tencent.mm.sdk.platformtools.m2.j(o0Var.f82422a, "onPageSwitchEnd, tryTransferFrom, isBack: " + rVar.f82452a, null);
                if (rVar.f82453b.m(true)) {
                    com.tencent.mm.plugin.appbrand.pip.o0 o0Var2 = rVar.f82453b;
                    if (o0Var2.C != null && o0Var2.f82437p != null) {
                        com.tencent.mm.plugin.appbrand.pip.n nVar = com.tencent.mm.plugin.appbrand.pip.n.OTHERS;
                        if (o0Var2.f82439r) {
                            nVar = com.tencent.mm.plugin.appbrand.pip.n.PIP_CLICKED;
                        } else if (!rVar.f82452a) {
                            nVar = com.tencent.mm.plugin.appbrand.pip.n.PAGE_RE_LAUNCH;
                        }
                        com.tencent.mm.plugin.appbrand.pip.o0 o0Var3 = rVar.f82453b;
                        ((com.tencent.mm.plugin.appbrand.pip.p0) o0Var3.C).b(o0Var3.f82437p.f82341i, nVar);
                    }
                    rVar.f82453b.a("onPageSwitchEnd 0");
                    if (!rVar.f82452a) {
                        com.tencent.mm.sdk.platformtools.m2.j(rVar.f82453b.f82422a, "onPageSwitchEnd, clearPipVideoRelated", null);
                    }
                    com.tencent.mm.plugin.appbrand.pip.o0 o0Var4 = rVar.f82453b;
                    boolean z16 = !rVar.f82452a;
                    o0Var4.e(z16, z16);
                }
                rVar.f82453b.f82439r = false;
                com.tencent.mm.plugin.appbrand.pip.o0 o0Var5 = rVar.f82453b;
                o0Var5.f82443v = false;
                o0Var5.f82442u = false;
            }
            com.tencent.mm.plugin.appbrand.pip.o0 o0Var6 = rVar.f82453b;
            if (o0Var6.f82442u && o0Var6.f82434m != null && (iVar = o0Var6.f82432k) != null) {
                iVar.c();
                com.tencent.mm.plugin.appbrand.pip.o0 o0Var7 = rVar.f82453b;
                o0Var7.f82442u = false;
                AppBrandPipContainerView appBrandPipContainerView = o0Var7.f82427f;
                if (appBrandPipContainerView != null) {
                    appBrandPipContainerView.f(true);
                }
                rVar.f82453b.f82447z.requestFocus();
            }
            if (com.tencent.mm.plugin.appbrand.pip.o0.b(rVar.f82453b)) {
                com.tencent.mm.plugin.appbrand.pip.o0 o0Var8 = rVar.f82453b;
                if (o0Var8.f82434m != null && o0Var8.f82427f != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(o0Var8.f82422a, "onPageSwitchEnd, transferFrom for other video is playing", null);
                    rVar.f82453b.f82427f.post(new com.tencent.mm.plugin.appbrand.pip.q(rVar));
                }
            }
        }
        this.F = false;
    }

    public void n(qd qdVar, u2 u2Var, u2 u2Var2, float f16) {
        com.tencent.mm.plugin.appbrand.pip.i iVar;
        o(qdVar, u2Var, u2Var2);
        M(qdVar, u2Var, u2Var2, f16);
        s4 s4Var = this.G;
        if (s4Var != null) {
            com.tencent.mm.plugin.appbrand.pip.o0 o0Var = ((com.tencent.mm.plugin.appbrand.pip.r) s4Var).f82453b;
            if (!o0Var.f82442u || o0Var.f82434m == null || (iVar = o0Var.f82432k) == null) {
                return;
            }
            if (o0Var.f82443v) {
                iVar.e(100.0f - f16);
            } else {
                iVar.e(f16);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02d5  */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(com.tencent.mm.plugin.appbrand.page.qd r20, com.tencent.mm.plugin.appbrand.page.u2 r21, com.tencent.mm.plugin.appbrand.page.u2 r22) {
        /*
            Method dump skipped, instructions count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.g3.o(com.tencent.mm.plugin.appbrand.page.qd, com.tencent.mm.plugin.appbrand.page.u2, com.tencent.mm.plugin.appbrand.page.u2):void");
    }

    public final p5 p(String str) {
        p5 p5Var;
        p5 p5Var2;
        boolean zC = false;
        boolean z16 = (getRuntime() == null || getRuntime().o0()) ? false : true;
        u6 u6Var = u6.f82033a;
        synchronized (u6.class) {
            List list = u6.f82034b;
            if (((ArrayList) list).size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewCachePool", "get fail, pageViewCache is empty", null);
                p5Var = null;
            } else {
                Object objRemove = ((ArrayList) list).remove(0);
                p5 p5Var3 = (p5) objRemove;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewCachePool", "get success, appBrandPageView:" + p5Var3, null);
                ViewGroup viewGroup = p5Var3.F;
                ViewParent parent = viewGroup != null ? viewGroup.getParent() : null;
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(p5Var3.F);
                }
                p5Var = (p5) objRemove;
            }
        }
        if (p5Var != null) {
            if (z16) {
                p5Var.Z = true;
            }
            p5Var.w0();
            synchronized (p5Var.f81877s1) {
                p5Var.f81879u1 = new int[0];
                p5Var.getComponentId();
            }
            p5Var.e("webviewIdChanged", String.format(Locale.ENGLISH, "{webviewId: %d}", Integer.valueOf(p5Var.getComponentId())), 0);
            return p5Var;
        }
        o4 o4Var = this.f81552i;
        if (o4Var != null ? o4Var.c(this.f81561u, str) : this.f81561u != null) {
            p5 p5Var4 = this.f81561u;
            this.f81561u = null;
            if (z16) {
                p5Var4.Z = true;
            }
            p5Var4.w0();
            removeView(p5Var4.F);
            return p5Var4;
        }
        o4 o4Var2 = this.f81552i;
        if (o4Var2 != null) {
            zC = o4Var2.c(this.f81560t, str);
        } else if (this.f81560t != null) {
            zC = true;
        }
        if (zC) {
            p5 p5Var5 = this.f81560t;
            this.f81560t = null;
            if (z16) {
                p5Var5.Z = true;
            }
            p5Var5.w0();
            removeView(p5Var5.F);
            return p5Var5;
        }
        o4 o4Var3 = this.f81552i;
        if (o4Var3 == null || (p5Var2 = o4Var3.a(this, str)) == null) {
            p5Var2 = null;
        }
        if (p5Var2 == null) {
            p5Var2 = new p5(null);
        }
        if (z16) {
            p5Var2.Z = true;
        }
        p5Var2.X = getDecorWidgetFactory();
        p5Var2.j1(getContext(), this.f81548e);
        return p5Var2;
    }

    public u2 q(int i16, boolean z16) {
        LinkedList linkedList = new LinkedList();
        synchronized (this.f81555o) {
            linkedList.addAll(this.f81557q);
            linkedList.addAll(this.f81556p);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                u2 u2Var = (u2) it.next();
                if (u2Var != null && u2Var.w(i16, z16) != null) {
                    return u2Var;
                }
            }
            return null;
        }
    }

    public p5 r(int i16, boolean z16) {
        p5 p5VarW;
        LinkedList linkedList = new LinkedList();
        synchronized (this.f81555o) {
            linkedList.addAll(this.f81557q);
            linkedList.addAll(this.f81556p);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                u2 u2Var = (u2) it.next();
                if (u2Var != null && (p5VarW = u2Var.w(i16, z16)) != null) {
                    return p5VarW;
                }
            }
            return null;
        }
    }

    public final void s() {
        LinkedList linkedList;
        synchronized (this.f81555o) {
            linkedList = new LinkedList(this.f81558r);
            this.f81558r.clear();
        }
        Iterator itDescendingIterator = linkedList.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            q4 q4Var = (q4) itDescendingIterator.next();
            q4Var.v5(true);
            q4Var.run();
            itDescendingIterator.remove();
        }
    }

    public void setActuallyVisible(boolean z16) {
        boolean z17 = this.f81550g != z16;
        this.f81550g = z16;
        if (z16 && z17) {
            u2 currentPage = getCurrentPage();
            if (currentPage != null) {
                currentPage.getCurrentPageView().G.setActuallyVisible(true);
            }
            super.setVisibility(0);
            if (this.f81551h) {
                P("setActuallyVisible");
            }
        }
        if (z16 || !z17) {
            return;
        }
        super.setVisibility(4);
    }

    public void setDecorWidgetFactory(od odVar) {
        if (odVar == null) {
            throw new NullPointerException("Should not be null");
        }
        this.f81563w = odVar;
    }

    public final void setDelegate(o4 o4Var) {
        if (this.f81552i != null) {
            throw new IllegalAccessError("Duplicated call!!!");
        }
        p4 p4Var = this.f81553m;
        if (p4Var != null) {
            com.tencent.mm.plugin.appbrand.pip.b0 b0Var = (com.tencent.mm.plugin.appbrand.pip.b0) p4Var;
            if (o4Var == null) {
                o4Var = new com.tencent.mm.plugin.appbrand.pip.z(b0Var);
            }
            o4Var = new com.tencent.mm.plugin.appbrand.pip.a0(b0Var, o4Var);
        }
        this.f81552i = o4Var;
    }

    public void setDelegateWrapperFactory(p4 p4Var) {
        this.f81553m = p4Var;
        o4 o4Var = this.f81552i;
        if (o4Var != null) {
            com.tencent.mm.plugin.appbrand.pip.b0 b0Var = (com.tencent.mm.plugin.appbrand.pip.b0) p4Var;
            b0Var.getClass();
            this.f81552i = new com.tencent.mm.plugin.appbrand.pip.a0(b0Var, o4Var);
        }
    }

    public void setOnPageSwitchListener(s4 s4Var) {
        Objects.toString(s4Var);
        this.G = s4Var;
    }

    public void setOnReadyListener(t4 t4Var) {
        this.C = t4Var;
    }

    public void setPageDidPushInCallback(u4 u4Var) {
        this.f81566z = u4Var;
    }

    public void setPageNavigationPushTimeout(long j16) {
        this.f81565y = Math.max(0L, j16);
    }

    public void setPipPageLifeCycleListener(x4 x4Var) {
        this.D = x4Var;
    }

    public void setPipVideoRelatedPage(u2 u2Var) {
        if (u2Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "setPipVideoRelatedPage, page(%s)", u2Var.getCurrentUrl());
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "setPipVideoRelatedPage, page is null", null);
        }
        this.f81562v = u2Var;
    }

    public u2 t(u2 u2Var) {
        synchronized (this.f81555o) {
            if (this.f81557q.contains(u2Var)) {
                return (u2) this.f81556p.peekFirst();
            }
            int iIndexOf = this.f81556p.indexOf(u2Var);
            if (iIndexOf >= this.f81556p.size() - 1) {
                return null;
            }
            return (u2) this.f81556p.get(iIndexOf + 1);
        }
    }

    public boolean u() {
        return false;
    }

    public void v(String str) throws JSONException {
        nh5.a.f(Looper.getMainLooper(), Looper.myLooper());
        z(str, qd.APP_LAUNCH, null);
    }

    public boolean w() {
        return false;
    }

    public void x(int i16, String str, JSONObject jSONObject, eb1.k kVar) {
        d0(new h3(this, i16, str, jSONObject, kVar));
    }

    public void y(u2 u2Var, String str) {
        d0(new i3(this, u2Var, str));
    }

    public final void z(String str, qd qdVar, JSONObject jSONObject) throws JSONException {
        boolean z16;
        String str2;
        x1 x1Var;
        x1 x1Var2;
        u2 u2Var;
        int iOptInt;
        u2 u2VarQ;
        if (this.f81548e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageContainer", "navigateToImpl destroyed, url[%s], type[%s]", str, qdVar);
            return;
        }
        ia iaVar = this.f81564x;
        iaVar.getClass();
        Integer numValueOf = Integer.valueOf(qdVar.ordinal());
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jHash = Objects.hash(numValueOf, Long.valueOf(SystemClock.elapsedRealtime()));
        iaVar.a(jHash, "routeStartTime", Long.valueOf(System.currentTimeMillis()), true);
        iaVar.a(jHash, "routePageOpenType", qdVar, false);
        boolean z18 = true;
        this.f81564x.a(jHash, "overrideEntryPagePath", Boolean.valueOf(this.f81548e.P().f258344J && TextUtils.isEmpty(ue.a0.a(str)) && (qdVar == qd.APP_LAUNCH || qdVar == qd.AUTO_RE_LAUNCH || qdVar == qd.RE_LAUNCH)), false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "navigateTo: %s, type[%s]", str, qdVar);
        String strB = com.tencent.mm.sdk.platformtools.x8.K0(str) ? this.f81548e.P().b() : str;
        if (strB.startsWith("?")) {
            strB = this.f81548e.P().b() + strB;
        }
        String str3 = strB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "navigateTo: %s fixed, type[%s]", str3, qdVar);
        s();
        if (jSONObject != null && (iOptInt = jSONObject.optInt(u6.f82035c, -1)) != -1 && (u2VarQ = q(iOptInt, false)) != null) {
            p5 p5VarI = u2VarQ.I(iOptInt);
            synchronized (u6.class) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewCachePool", "add appbrandPageView:" + u6.f82033a, null);
                if (p5VarI != null) {
                    ((ArrayList) u6.f82034b).add(p5VarI);
                }
            }
        }
        qd qdVar2 = qd.SWITCH_TAB;
        if (qdVar == qdVar2) {
            u2 currentPage = getCurrentPage();
            synchronized (this.f81555o) {
                u2 u2Var2 = (u2) this.f81556p.peekFirst();
                x1Var = ((u2Var2 instanceof x1) && u2Var2.y(str3)) ? (x1) u2Var2 : null;
            }
            if (x1Var != null) {
                z16 = false;
                x1Var.S(jHash, str3, new p3(this, currentPage, new w4[1], jHash), qdVar2);
                str2 = str3;
            } else {
                z16 = false;
                synchronized (this.f81555o) {
                    if (this.f81556p.size() >= 2) {
                        ListIterator listIterator = this.f81556p.listIterator(1);
                        while (listIterator.hasNext()) {
                            u2 u2Var3 = (u2) listIterator.next();
                            if ((u2Var3 instanceof x1) && u2Var3.y(str3)) {
                                x1Var2 = (x1) u2Var3;
                                break;
                            }
                        }
                    }
                    x1Var2 = null;
                }
                if (x1Var2 != null) {
                    w4[] w4VarArr = new w4[1];
                    q3 q3Var = new q3(this, currentPage, w4VarArr);
                    qd qdVar3 = qd.SWITCH_TAB;
                    x1Var2.S(jHash, str3, q3Var, qdVar3);
                    synchronized (this.f81555o) {
                        u2Var = (u2) this.f81556p.getFirst();
                    }
                    i(u2Var, x1Var2);
                    str2 = str3;
                    j0(jHash, x1Var2, u2Var, qdVar3, w4VarArr[0]);
                    z18 = true;
                } else {
                    str2 = str3;
                    z18 = false;
                }
            }
            if (z18) {
                return;
            }
        } else {
            z16 = false;
            str2 = str3;
        }
        m4 m4Var = new m4(this, str2, qdVar, jHash, jSONObject);
        o4 o4Var = this.f81552i;
        if (o4Var != null ? o4Var.b(str2, qdVar, this, m4Var) : z16) {
            return;
        }
        m4Var.a();
    }
}
