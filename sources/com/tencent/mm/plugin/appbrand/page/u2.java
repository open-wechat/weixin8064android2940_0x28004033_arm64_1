package com.tencent.mm.plugin.appbrand.page;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.skyline.IRouteDoneCallback;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class u2 extends SwipeBackLayout {
    public g3 G;
    public View H;
    public boolean I;

    /* renamed from: J */
    public boolean f82029J;
    public boolean K;
    public final int L;
    public final Map M;
    public final Set N;
    public int P;
    public int Q;
    public boolean R;
    public final boolean[] S;
    public final el5.e T;
    public boolean U;

    public u2(Context context, g3 g3Var) {
        super(context, null);
        this.I = true;
        this.f82029J = false;
        this.K = false;
        this.M = new HashMap();
        this.N = new HashSet();
        this.R = false;
        this.S = new boolean[]{false};
        this.T = new s2(this);
        this.U = false;
        this.G = g3Var;
        int iT = getPageContainer().T();
        if (iT <= 0) {
            this.L = super.getEdgeSize();
        } else {
            setEdgeSize(iT);
            this.L = iT;
        }
    }

    private String getLocalClassName() {
        return getClass().getName().replaceFirst(Pattern.quote("com.tencent.mm.plugin.appbrand"), "");
    }

    public boolean A(int[] iArr, int i16) {
        if (iArr == null || iArr.length == 0) {
            return true;
        }
        for (int i17 : iArr) {
            if (i17 == i16) {
                return true;
            }
        }
        return false;
    }

    public void B() {
        je.g.b("AppBrandPageProfile| " + getLocalClassName() + " initView()", new r2(this));
    }

    public abstract void C(long j16, String str, qd qdVar);

    public void D() {
    }

    public abstract void E();

    public abstract void F();

    public abstract void G();

    public final void H(float f16) {
        boolean z16 = this.I;
        if (z16) {
            if (f16 >= 0.0f) {
                setVisibility(0);
            } else if (z16) {
                setVisibility(4);
            }
        }
        clearAnimation();
        setTranslationX((getWidth() / 4.0f) * (1.0f - f16) * (-1.0f));
    }

    public p5 I(int i16) {
        return null;
    }

    public void J(eb1.n nVar, eb1.l lVar) {
        if (nVar == null) {
            return;
        }
        synchronized (this.M) {
            if (lVar == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPage", "[registerNavigateBackInterceptionInfo] remove " + nVar, null);
            } else {
                ((HashMap) this.M).put(nVar, lVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPage", "[registerNavigateBackInterceptionInfo] add " + nVar, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPage", "[registerNavigateBackInterceptionInfo] navigateBackInterceptionInfos size=" + ((HashMap) this.M).size(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K() {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.page.g3 r0 = r5.G
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r0 = r0.getRuntime()
            boolean r0 = r0.s1()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L58
            com.tencent.mm.plugin.appbrand.page.p5 r0 = r5.getCurrentPageView()
            int r0 = r0.N0()
            if (r0 <= r2) goto L1a
            r0 = r2
            goto L1b
        L1a:
            r0 = r1
        L1b:
            if (r0 == 0) goto L22
            r5.setEnableGesture(r1)
            goto La4
        L22:
            com.tencent.mm.plugin.appbrand.page.g3 r0 = r5.G
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r3 = r0.getRuntime()
            boolean r3 = r3.f70475p1
            if (r3 == 0) goto L2e
            r0 = r1
            goto L54
        L2e:
            int r3 = r0.getActualPageStackSize()
            if (r3 <= r2) goto L36
            r3 = r1
            goto L37
        L36:
            r3 = r2
        L37:
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r4 = r0.getRuntime()
            boolean r4 = r4.u0()
            if (r4 == 0) goto L4c
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r4 = r0.getRuntime()
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r4 = r4.f0()
            if (r4 == 0) goto L4c
            r3 = r1
        L4c:
            if (r3 == 0) goto L53
            boolean r0 = r0.w()
            goto L54
        L53:
            r0 = r2
        L54:
            r5.setEnableGesture(r0)
            goto La4
        L58:
            com.tencent.mm.plugin.appbrand.page.g3 r0 = r5.G
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r0 = r0.getRuntime()
            boolean r0 = r0.f70475p1
            if (r0 != 0) goto La1
            com.tencent.mm.plugin.appbrand.page.p5 r0 = r5.getCurrentPageView()
            int r0 = r0.N0()
            if (r0 <= r2) goto L6e
            r0 = r2
            goto L6f
        L6e:
            r0 = r1
        L6f:
            if (r0 == 0) goto L72
            goto La1
        L72:
            com.tencent.mm.plugin.appbrand.page.g3 r0 = r5.G
            int r3 = r0.getActualPageStackSize()
            if (r3 > r2) goto L9c
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r0 = r0.getRuntime()
            boolean r3 = r0.s1()
            if (r3 != 0) goto L94
            boolean r3 = r0.f70494y0
            if (r3 == 0) goto L8e
            boolean r0 = r0.f70475p1
            if (r0 != 0) goto L8e
            r0 = r2
            goto L8f
        L8e:
            r0 = r1
        L8f:
            if (r0 == 0) goto L92
            goto L9c
        L92:
            r0 = r1
            goto L9d
        L94:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Stub!"
            r0.<init>(r1)
            throw r0
        L9c:
            r0 = r2
        L9d:
            r5.setEnableGesture(r0)
            goto La4
        La1:
            r5.setEnableGesture(r1)
        La4:
            r5.setEdgeTrackingEnabled(r2)
            com.tencent.mm.plugin.appbrand.page.g3 r0 = r5.G
            int r0 = r0.Y(r5)
            r5.setOrientation(r0)
            int r0 = r5.L
            r5.setEdgeSize(r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            r5.H(r0)
            boolean[] r0 = r5.S
            r0[r1] = r1
            r5.R = r1
            r5.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.u2.K():void");
    }

    public void L(long j16, String str) {
        throw new UnsupportedOperationException();
    }

    public final void M(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            ((rd5.t0) rd5.t0.f344539d).B(new p2(this, runnable));
            return;
        }
        Object tag = getTag(R.id.yo);
        if (tag instanceof Animator) {
            ((Animator) tag).addListener(new q2(this, runnable));
        } else if (getAnimation() == null) {
            runnable.run();
        } else {
            ((HashSet) this.N).add(runnable);
        }
    }

    public boolean N() {
        return getCurrentPageView().P1();
    }

    public abstract void O(String str, p5 p5Var);

    public String getAppId() {
        return this.G.getAppId();
    }

    public g3 getContainer() {
        return this.G;
    }

    public final View getContentView() {
        return this.H;
    }

    public abstract p5 getCurrentPageView();

    public final int getCurrentRenderPagesCount() {
        p5 currentPageView = getCurrentPageView();
        if (currentPageView == null) {
            return 1;
        }
        return currentPageView.N0();
    }

    public abstract String getCurrentUrl();

    public h21.f getPageConfig() {
        return getCurrentPageView().W0();
    }

    public final g3 getPageContainer() {
        return this.G;
    }

    public final AppBrandRuntime getRuntime() {
        return this.G.getRuntime();
    }

    public void j(p5 p5Var, AppBrandPageFullScreenView appBrandPageFullScreenView) {
        if (appBrandPageFullScreenView == null || appBrandPageFullScreenView.getParent() != null) {
            return;
        }
        View view = this.H;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).addView(appBrandPageFullScreenView, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public abstract void k();

    public abstract View l();

    public boolean o(long j16, String str, qd qdVar, JSONObject jSONObject) throws JSONException {
        nh5.a.g(null, N());
        if (!getCurrentPageView().H0(j16, str, qdVar, jSONObject, true)) {
            return false;
        }
        O(str, getCurrentPageView());
        v(j16, "onAppRoute", qdVar, null, jSONObject);
        return true;
    }

    @Override // android.view.View
    public final void onAnimationEnd() {
        super.onAnimationEnd();
        HashSet hashSet = (HashSet) this.N;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        hashSet.clear();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        if (this.I) {
            this.f82029J = true;
        }
        p5 currentPageView = getCurrentPageView();
        if (currentPageView == null || currentPageView.Y0() == null) {
            return;
        }
        for (Object obj : ((yd.a) currentPageView.Y0()).E()) {
            if (obj instanceof db1.c) {
                ((db1.c) obj).onConfigurationChanged(configuration);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (!this.K && this.I && !this.f82029J && this.P > 0 && this.Q > 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.P, 1073741824), View.MeasureSpec.makeMeasureSpec(this.Q, 1073741824));
            return;
        }
        super.onMeasure(i16, i17);
        this.P = getMeasuredWidth();
        this.Q = getMeasuredHeight();
    }

    public int p(int i16, JSONObject jSONObject, final boolean z16) throws JSONException {
        Integer numValueOf;
        p5 currentPageView = getCurrentPageView();
        int iIntValue = 0;
        if (currentPageView != null && currentPageView.P1()) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            final long jHash = Objects.hash(2, Long.valueOf(SystemClock.elapsedRealtime()));
            nh5.a.g(null, currentPageView.P1());
            try {
                synchronized (currentPageView.f81877s1) {
                    int iMin = Math.min(currentPageView.N0() - 1, Math.max(i16, 0));
                    for (int i17 = 0; i17 < iMin; i17++) {
                        be beVar = currentPageView.f81881w1;
                        Objects.requireNonNull(beVar);
                        ((m) beVar).d();
                    }
                    numValueOf = Integer.valueOf(iMin);
                }
                iIntValue = numValueOf.intValue();
            } catch (Exception unused) {
            }
            if (iIntValue > 0) {
                final ne.w wVar = (ne.w) ((db1.b) currentPageView.Y0().s(db1.b.class));
                wVar.j0().navigateBack(wVar.M(), wVar.O(), iIntValue, z16, new ne.d0(wVar, new IRouteDoneCallback() { // from class: ne.w$$a
                    @Override // com.tencent.skyline.IRouteDoneCallback
                    public final void onDone() throws JSONException {
                        w wVar2 = wVar;
                        if (wVar2.N() == null || !z16) {
                            return;
                        }
                        wVar2.N().q(jHash, qd.NAVIGATE_BACK, null);
                    }
                }));
            }
            O(getCurrentPageView().e1(), getCurrentPageView());
            if (z16) {
                v(jHash, "onAppRoute", qd.NAVIGATE_BACK, null, jSONObject);
            }
        }
        return iIntValue;
    }

    public final void q(long j16, qd qdVar, JSONObject jSONObject) throws JSONException {
        nh5.a.g(null, N());
        v(j16, "onAppRouteDone", qdVar, null, jSONObject);
        K();
        if (qdVar == qd.NAVIGATE_BACK) {
            z();
        }
    }

    public abstract void s(String str, String str2, int[] iArr);

    public void setForceDisableMeasureCache(boolean z16) {
        this.K = z16;
    }

    public abstract void setInitialUrl(String str);

    public void setIsAnimating(boolean z16) {
        p5 currentPageView = getCurrentPageView();
        if (currentPageView != null) {
            currentPageView.G1(z16);
        }
    }

    public final void t(long j16, qd qdVar, w4 w4Var, JSONObject jSONObject) throws JSONException {
        v(j16, "onAppRoute", qdVar, w4Var, jSONObject);
    }

    public final void u(long j16, qd qdVar) throws JSONException {
        if (this.G == null) {
            return;
        }
        D();
        v(j16, "onAppRouteDone", qdVar, null, null);
        this.G.k(getCurrentPageView());
        ia iaVar = this.G.f81564x;
        iaVar.getClass();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        iaVar.a(j16, "routeStartTime", Long.valueOf(System.currentTimeMillis()), false);
    }

    public final void v(long j16, String str, qd qdVar, w4 w4Var, JSONObject jSONObject) throws JSONException {
        qd qdVar2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        jc1.l.e(getAppId(), "internal:prepare", ym5.l.k(new String[]{"dispatchRoute", str, qdVar.name()}, "-"));
        HashMap map = new HashMap();
        boolean zEquals = "onAppRouteDone".equals(str);
        String currentUrl = getCurrentUrl();
        String strA = ue.a0.a(currentUrl);
        Map mapC = ue.a0.c(currentUrl);
        map.put(ConstantsKinda.INTENT_LITEAPP_PATH, strA);
        map.put("query", mapC);
        map.put("rawPath", currentUrl);
        Map map2 = (Map) this.G.f81564x.f81664c.get(j16);
        boolean z16 = map2 != null && (map2.get("overrideEntryPagePath") instanceof Boolean) && ((Boolean) map2.get("overrideEntryPagePath")).booleanValue();
        map.put("overrideEntryPagePath", Boolean.valueOf(z16));
        ia iaVar = this.G.f81564x;
        iaVar.getClass();
        if (iaVar.f81663b.get(j16, null) != qdVar || (qdVar2 = (qd) iaVar.f81662a.get(j16, null)) == null) {
            qdVar2 = qdVar;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer.AppRouteMetricsContext", "restore target(%s) -> source(%s), routeId:%d, isAppRouteDone:%b", qdVar, qdVar2, Long.valueOf(j16), Boolean.valueOf(zEquals));
        }
        map.put("openType", qdVar2.f81953d);
        if (w4Var != null) {
            map.put("pipMode", w4Var.f82094d);
        }
        if (!zEquals) {
            map.put("qualityData", map2);
            db1.e eVar = (db1.e) getCurrentPageView().P0(db1.e.class);
            map.put("resizing", Boolean.valueOf(eVar != null && eVar.d()));
            if (qd.NAVIGATE_BACK != qdVar) {
                h21.r appConfig = this.G.getAppConfig();
                if (((!appConfig.f258345d || (jSONObject5 = appConfig.F) == null || jSONObject5.length() == 0) ? appConfig.E : appConfig.F) != null) {
                    h21.r appConfig2 = this.G.getAppConfig();
                    map.put(WxaLiteAppInfo.KEY_PAGE, ((!appConfig2.f258345d || (jSONObject4 = appConfig2.F) == null || jSONObject4.length() == 0) ? appConfig2.E : appConfig2.F).opt(strA));
                }
                h21.r appConfig3 = this.G.getAppConfig();
                if (((!appConfig3.f258345d || (jSONObject3 = appConfig3.H) == null || jSONObject3.length() == 0) ? appConfig3.G : appConfig3.H) != null) {
                    String strT = ym5.l.t(strA, 0, strA.lastIndexOf(".html"));
                    h21.r appConfig4 = this.G.getAppConfig();
                    map.put("preloadRule", ((!appConfig4.f258345d || (jSONObject2 = appConfig4.H) == null || jSONObject2.length() == 0) ? appConfig4.G : appConfig4.H).opt(strT));
                }
            }
        }
        getCurrentPageView().t1(zEquals, map, qdVar, jSONObject);
        int iOptInt = getCurrentPageView().P1() ? ((JSONObject) map.get("singlePageData")).optInt("pageId", 0) : getCurrentPageView().getComponentId();
        ue.f.d(map);
        String string = new JSONObject(map).toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPage", "dispatchRoute, appId:%s, event:%s, type:%s, webviewId:%d, pageId:%d, rawPath:%s, data:%s overrideEntryPagePath:%s", getAppId(), str, qdVar.f81953d, Integer.valueOf(getCurrentPageView().getComponentId()), Integer.valueOf(iOptInt), currentUrl, string, "" + z16);
        getCurrentPageView().d(str, string, null);
        jc1.l.g(getAppId());
    }

    public abstract p5 w(int i16, boolean z16);

    public eb1.l x(eb1.n nVar) {
        eb1.l lVar;
        synchronized (this.M) {
            lVar = (eb1.l) ((HashMap) this.M).get(nVar);
        }
        return lVar;
    }

    public abstract boolean y(String str);

    public final void z() {
        ue.p.a(getContext());
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1VarD = com.tencent.mm.plugin.appbrand.widget.input.g1.d(getContentView());
        if (g1VarD != null) {
            g1VarD.c();
        }
    }
}
