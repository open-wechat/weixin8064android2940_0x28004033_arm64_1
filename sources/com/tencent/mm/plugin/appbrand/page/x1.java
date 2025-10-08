package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.tabbar.AppBrandTabBarItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class x1 extends u2 {
    public String V;
    public final SparseIntArray W;

    /* renamed from: l1 */
    public FrameLayout f82132l1;

    /* renamed from: p0 */
    public ViewGroup f82133p0;

    /* renamed from: p1 */
    public p5 f82134p1;

    /* renamed from: q1 */
    public final Map f82135q1;

    /* renamed from: r1 */
    public final SparseArray f82136r1;

    /* renamed from: s1 */
    public boolean f82137s1;

    /* renamed from: t1 */
    public boolean f82138t1;

    /* renamed from: u1 */
    public final Runnable f82139u1;

    /* renamed from: v1 */
    public final Runnable f82140v1;

    /* renamed from: w1 */
    public final LinkedList f82141w1;

    /* renamed from: x0 */
    public qe1.t f82142x0;

    /* renamed from: y0 */
    public boolean f82143y0;

    public x1(Context context, g3 g3Var) {
        super(context, g3Var);
        this.W = new SparseIntArray();
        this.f82143y0 = false;
        this.f82135q1 = new HashMap();
        this.f82136r1 = new SparseArray();
        this.f82137s1 = false;
        this.f82138t1 = false;
        this.f82139u1 = new y1(this);
        this.f82140v1 = new a2(this);
        this.f82141w1 = new LinkedList();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void C(long j16, String str, qd qdVar) {
        S(j16, str, null, qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void D() {
        getCurrentPageView().getClass();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void E() {
        getCurrentUrl();
        getCurrentPageView().p1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void F() {
        getCurrentUrl();
        p5 p5Var = this.f82134p1;
        if (p5Var != null) {
            p5Var.s1();
        }
        T(new x1$$d());
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void G() {
        getCurrentUrl();
        K();
        setVisibility(0);
        getCurrentPageView().u1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public p5 I(int i16) {
        i2 i2Var;
        String str;
        p5 p5Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiplePage", "recycleAppBrandPageView webviewId:%d", Integer.valueOf(i16));
        Map map = this.f82135q1;
        Iterator it = ((HashMap) map).keySet().iterator();
        while (true) {
            i2Var = null;
            if (!it.hasNext()) {
                str = "";
                p5Var = null;
                break;
            }
            str = (String) it.next();
            p5Var = (p5) ((HashMap) map).get(str);
            if (p5Var != null && i16 == p5Var.getComponentId()) {
                p5Var.r0();
                break;
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            u6 u6Var = u6.f82033a;
            ((HashMap) map).put(str, u6.f82036d);
            LinkedList linkedList = this.f82141w1;
            Iterator it5 = linkedList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                i2 i2Var2 = (i2) it5.next();
                if (str.equals(i2Var2.f81638d)) {
                    i2Var = i2Var2;
                    break;
                }
            }
            if (i2Var != null) {
                removeCallbacks(i2Var);
                linkedList.remove(i2Var);
            }
        }
        return p5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public boolean N() {
        return super.N() && this.f82143y0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void O(String str, p5 p5Var) {
        this.V = str;
        this.W.put(str.hashCode(), 1);
        ((HashMap) this.f82135q1).put(ue.a0.a(str), p5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P(long r22, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.x1.P(long, java.lang.String):void");
    }

    public final void Q(boolean z16) {
        LinkedList linkedList = this.f82141w1;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            i2 i2Var = (i2) it.next();
            removeCallbacks(i2Var);
            if (z16) {
                i2Var.run();
            } else {
                i2Var.f81640f = true;
            }
        }
        linkedList.clear();
    }

    public synchronized p5 R(boolean z16) {
        if (z16) {
            return (p5) ((HashMap) this.f82135q1).get(ue.a0.a(this.V));
        }
        p5 p5Var = this.f82134p1;
        if (p5Var != null) {
            return p5Var;
        }
        return (p5) ((HashMap) this.f82135q1).get(ue.a0.a(this.V));
    }

    public final void S(long j16, String str, h2 h2Var, qd qdVar) {
        AtomicBoolean atomicBoolean;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiplePage", "AppBrandPageProfile| loadUrl, appId:%s, url:%s", getAppId(), str);
        if (ym5.l.c(str, this.V) && this.W.get(str.hashCode(), 0) == 1) {
            if (h2Var != null) {
                h2Var.b(this, str);
                h2Var.a(this, str);
                return;
            }
            return;
        }
        int iB = this.f82142x0.b(str);
        if (iB < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMultiplePage", "loadUrl, index not found, appId:%s, url:%s", getAppId(), str);
            if (h2Var != null) {
                h2Var.c(this, str);
                return;
            }
            return;
        }
        Q(true);
        p5 p5VarR = R(true);
        this.V = str;
        this.W.put(str.hashCode(), 1);
        this.f82142x0.f(iB);
        p5 p5Var = (p5) ((HashMap) this.f82135q1).get(ue.a0.a(str));
        if (!(p5Var == null ? true : p5Var.equals(u6.f82036d))) {
            String strA = ue.a0.a(str);
            p5 p5Var2 = (p5) ((HashMap) this.f82135q1).get(strA);
            if (p5Var2.P1() && !ym5.l.c(p5Var2.e1(), strA)) {
                p5Var2.H0(j16, str, qd.SWITCH_TAB, null, false);
            }
            if (h2Var != null) {
                h2Var.b(this, str);
            }
            P(j16, str);
            if (h2Var != null) {
                h2Var.a(this, str);
                return;
            }
            return;
        }
        if (p5VarR != null && p5VarR.P1() && p5VarR.Q1(str)) {
            ((HashMap) this.f82135q1).put(ue.a0.a(str), p5VarR);
        } else {
            String strA2 = ue.a0.a(str);
            synchronized (this) {
                p5VarR = this.f82134p1;
                if (p5VarR != null) {
                    this.f82134p1 = null;
                } else {
                    p5VarR = getContainer().p(strA2);
                    p5VarR.W = this;
                }
                ((HashMap) this.f82135q1).put(strA2, p5VarR);
                this.f82132l1.addView(p5VarR.F, 0);
            }
        }
        p5 p5Var3 = p5VarR;
        boolean[] zArr = new boolean[1];
        d2 d2Var = new d2(this, h2Var, zArr, str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiplePage", "loadAndWait appId[%s] url[%s]", getAppId(), str);
        e2 e2Var = new e2(this, str, j16, d2Var);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        try {
        } catch (Throwable th6) {
            th = th6;
            atomicBoolean = atomicBoolean2;
        }
        try {
            p5Var3.h0(new f2(this, p5Var3, atomicBoolean2, e2Var, System.currentTimeMillis(), str));
            if (((HashMap) this.f82135q1).size() > 1) {
                this.f82141w1.addLast(e2Var);
                postDelayed(e2Var, 500L);
            }
            this.f82137s1 = true;
            if (!p5Var3.P1() || ym5.l.e(ue.a0.a(p5Var3.f81875q1))) {
                p5Var3.n1(j16, str, qdVar);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMultiplePage", "[perf] customRoute[switchTab] in loadAndWait", null);
                p5Var3.H0(j16, str, qd.SWITCH_TAB, null, false);
            }
            atomicBoolean2.set(true);
            if (h2Var != null) {
                h2Var.b(this, str);
                zArr[0] = true;
            }
        } catch (Throwable th7) {
            th = th7;
            atomicBoolean = atomicBoolean2;
            atomicBoolean.set(true);
            throw th;
        }
    }

    public final void T(f4.a aVar) {
        Iterator it = new t0.d(((HashMap) this.f82135q1).values()).iterator();
        while (it.hasNext()) {
            aVar.accept((p5) it.next());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public synchronized p5 getCurrentPageView() {
        return R(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public String getCurrentUrl() {
        return this.V;
    }

    public qe1.t getTabBar() {
        return this.f82142x0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void j(p5 p5Var, AppBrandPageFullScreenView appBrandPageFullScreenView) {
        if (p5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMultiplePage", "getCurrentFullScreenView err, pageView is null", null);
            return;
        }
        if (appBrandPageFullScreenView == null || appBrandPageFullScreenView.getParent() != null) {
            return;
        }
        ViewGroup viewGroup = this.f82133p0;
        if (viewGroup instanceof ViewGroup) {
            viewGroup.addView(appBrandPageFullScreenView, new ViewGroup.LayoutParams(-1, -1));
            this.f82136r1.put(p5Var.hashCode(), appBrandPageFullScreenView);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void k() {
        this.f82138t1 = true;
        p5 p5Var = this.f82134p1;
        if (p5Var != null) {
            p5Var.F();
        }
        T(new x1$$a());
        Q(false);
        removeCallbacks(this.f82139u1);
        removeCallbacks(this.f82140v1);
        qe1.t tVar = this.f82142x0;
        if (tVar != null) {
            tVar.setClickListener(null);
            this.f82142x0.a();
            this.f82142x0 = null;
        }
        this.f82132l1 = null;
        ((HashMap) this.f82135q1).clear();
        removeAllViews();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public View l() {
        if (this.f82133p0 == null) {
            j2 j2Var = new j2(this, getContext());
            this.f82132l1 = new FrameLayout(getContext());
            this.f82142x0 = (qe1.t) je.g.a("createTabBar", new di5.a() { // from class: com.tencent.mm.plugin.appbrand.page.x1$$b
                @Override // di5.a
                public final Object invoke() {
                    x1 x1Var = this.f82144d;
                    qe1.t tVar = (qe1.t) x1Var.getContainer().getDecorWidgetFactory().a(x1Var.getContext(), qe1.t.class);
                    tVar.setId(R.id.yn);
                    h21.n nVarE = x1Var.getContainer().getAppConfig().e();
                    tVar.setPosition(nVarE.f258249a);
                    tVar.e(new qe1.g(tVar, nVarE.f258250b, nVarE.f258251c, nVarE.f258252d, nVarE.f258253e));
                    Iterator it = nVarE.f258255g.iterator();
                    while (it.hasNext()) {
                        h21.o oVar = (h21.o) it.next();
                        AppBrandTabBarItem appBrandTabBarItem = (AppBrandTabBarItem) x1Var.getContainer().getDecorWidgetFactory().a(x1Var.getContext(), AppBrandTabBarItem.class);
                        String str = oVar.f258262a;
                        qe1.r rVar = new qe1.r();
                        rVar.f336045b = new qe1.v(oVar.f258264c, new qe1.h(tVar));
                        rVar.f336046c = new qe1.v(oVar.f258265d, new qe1.i(tVar));
                        rVar.f336047d = oVar.f258263b;
                        rVar.f336044a = str;
                        tVar.f336060m.add(new Pair(rVar.f336045b, rVar.f336046c));
                        if (rVar.f336047d == null && (rVar.f336045b.a() == null || rVar.f336046c.a() == null)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageTabBar", "illegal data", null);
                        } else {
                            if (appBrandTabBarItem == null) {
                                appBrandTabBarItem = new AppBrandTabBarItem(tVar.getContext());
                            }
                            tVar.g(appBrandTabBarItem, rVar);
                            qd1.m.a(appBrandTabBarItem, null, null, false, null, null, null, new qe1.j(tVar, rVar), null, null, null, null, null);
                            appBrandTabBarItem.setOnClickListener(new qe1.k(tVar));
                            tVar.f336059i.add(rVar);
                            tVar.f336055e.addView(appBrandTabBarItem);
                        }
                    }
                    tVar.setClickListener(new b2(x1Var, nVarE));
                    return tVar;
                }
            });
            if (getContainer().getAppConfig().e().f258254f) {
                this.f82142x0.setVisibility(8);
                this.f82143y0 = true;
            }
            if ("top".equals(getContainer().getAppConfig().e().f258249a)) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                j2Var.addView(this.f82132l1, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.addRule(10);
                j2Var.addView(this.f82142x0, layoutParams2);
            } else {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams3.addRule(12);
                j2Var.addView(this.f82142x0, layoutParams3);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams4.addRule(2, this.f82142x0.getId());
                layoutParams4.removeRule(12);
                j2Var.addView(this.f82132l1, layoutParams4);
            }
            this.f82133p0 = j2Var;
            p5 p5VarP = getContainer().p(this.V);
            this.f82134p1 = p5VarP;
            p5VarP.W = this;
            String currentUrl = getCurrentUrl();
            p5VarP.D = ue.a0.a(currentUrl);
            p5VarP.E = currentUrl;
        }
        return this.f82133p0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (view2 instanceof rd1.l) {
            if (!this.f82138t1) {
                post(this.f82139u1);
            }
            if (this.f82138t1) {
                return;
            }
            Runnable runnable = this.f82140v1;
            removeCallbacks(runnable);
            post(runnable);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (!this.f82138t1) {
            post(this.f82139u1);
        }
        if (this.f82138t1) {
            return;
        }
        Runnable runnable = this.f82140v1;
        removeCallbacks(runnable);
        post(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void s(final String str, final String str2, final int[] iArr) {
        p5 p5Var = this.f82134p1;
        if (p5Var != null && A(iArr, p5Var.getComponentId())) {
            this.f82134p1.e(str, str2, 0);
        }
        T(new f4.a() { // from class: com.tencent.mm.plugin.appbrand.page.x1$$c
            @Override // f4.a
            public final void accept(Object obj) {
                p5 p5Var2 = (p5) obj;
                x1 x1Var = this.f82145a;
                x1Var.getClass();
                if (x1Var.A(iArr, p5Var2.getComponentId())) {
                    p5Var2.e(str, str2, 0);
                }
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void setInitialUrl(String str) {
        this.V = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public p5 w(int i16, boolean z16) {
        for (p5 p5Var : ((HashMap) this.f82135q1).values()) {
            if (z16 && p5Var.P1()) {
                if (p5Var.D0(i16)) {
                    return p5Var;
                }
            } else if (p5Var.getComponentId() == i16) {
                return p5Var;
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public boolean y(String str) {
        return this.f82142x0.b(str) != -1;
    }
}
