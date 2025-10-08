package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityLibInjectStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualityPageframeInjectStruct;
import com.tencent.mm.plugin.appbrand.cf;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class f7 extends pc implements com.tencent.mm.plugin.appbrand.jsapi.file.p0 {
    public long F;
    public long G;
    public final Set H;
    public final Set I;

    /* renamed from: J */
    public la f81524J;
    public final ea K;

    public f7(h7 h7Var) {
        super(h7Var);
        this.H = new HashSet();
        this.I = Collections.synchronizedSet(new HashSet());
        this.f81524J = null;
        this.K = new z6(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public void A(View view) {
        super.A(view);
        ((h7) F()).Q0().d(new x6(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public com.tencent.mm.plugin.appbrand.performance.v L() {
        return new com.tencent.mm.plugin.appbrand.performance.c0((h7) F());
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a
    public bb T() {
        Objects.requireNonNull(k0());
        if (!k0().v(2002) || !k0().v(2004)) {
            return null;
        }
        xe1.n nVar = xe1.n.f422849a;
        return new b7(this, this);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public void X(String str) {
        super.X(str);
        com.tencent.mm.plugin.appbrand.report.s0.m(H(), 27, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00a8  */
    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a0(com.tencent.luggage.sdk.jsapi.component.n r27, boolean r28, long r29, long r31, java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.f7.a0(com.tencent.luggage.sdk.jsapi.component.n, boolean, long, long, java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a
    public boolean b0(qd qdVar) {
        c71.b2.a(H());
        if (cf.a(((h7) F()).T1()) || ((h7) F()).T1().a0().D1.c() || ((h7) F()).T1().x1() || ((h7) F()).T1().w2()) {
            return false;
        }
        return super.b0(qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc
    public za f0(Context context) {
        String string;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.F = SystemClock.elapsedRealtime();
        a7 a7Var = new a7(this, context);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object objInvoke = a7Var.invoke();
        if (objInvoke instanceof je.f) {
            string = ((je.f) objInvoke).R();
        } else if (objInvoke == null || (string = objInvoke.toString()) == null) {
            string = "";
        }
        boolean zA = com.tencent.mm.plugin.appbrand.utils.s4.a();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (jElapsedRealtime2 <= 32 || !zA) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.Utils.Profile", "runProfiled:log:onCreateRealWebView cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.Utils.Profile", "block main thread and skip " + ((int) (jElapsedRealtime2 / 16)) + " frames! runProfiled:log:onCreateRealWebView cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
        }
        p9 p9Var = (p9) objInvoke;
        p9Var.setOverScrolledListener(this.K);
        return p9Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc
    public final void g0(String str, long j16, long j17) {
        boolean zO0;
        if (F() != null && S()) {
            com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
            com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) F();
            com.tencent.mm.plugin.appbrand.service.c0 c0VarC1 = ((h7) F()).c1();
            if (c0VarC1 == null) {
                zO0 = false;
            } else {
                zO0 = c0VarC1.O0();
                if (!zO0) {
                    zO0 = true;
                }
            }
            hVar.k(yVar, str, j16, j17, zO0, 0L);
        }
    }

    @Override // yd.a
    /* renamed from: j0 */
    public com.tencent.mm.plugin.appbrand.k6 J() {
        return (com.tencent.mm.plugin.appbrand.k6) super.J();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public boolean k(String str, qd qdVar) {
        p9 p9VarK0;
        this.G = System.currentTimeMillis();
        ((wc) this.f81318g).O(new e7(this));
        try {
            J();
            if (com.tencent.mm.plugin.appbrand.k6.W2) {
                Context contextI = I();
                Object obj = u3.j.f369215a;
                AccessibilityManager accessibilityManager = (AccessibilityManager) u3.f.b(contextI, AccessibilityManager.class);
                if (accessibilityManager != null && !accessibilityManager.isTouchExplorationEnabled()) {
                    ((h7) F()).F.setContentDescription(ue.a0.a(str));
                }
            }
        } catch (Exception unused) {
        }
        com.tencent.mm.plugin.appbrand.k6 k6VarT1 = F() != null ? ((h7) F()).T1() : null;
        if (k6VarT1 != null && k6VarT1.a0().D1.f72940h && (p9VarK0 = k0()) != null && p9VarK0.getSettings() != null) {
            p9VarK0.getSettings().B(0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewRendererWC", "[applyDarkModeConfig] set FORCE_DARK_OFF reason[ half screen force-light-mode]", null);
        }
        ((wc) this.f81318g).f(((h7) F()).getF139119d());
        boolean zK = super.k(str, qdVar);
        com.tencent.mm.plugin.appbrand.c0.b((h7) F());
        return zK;
    }

    public p9 k0() {
        za zaVar = this.f81318g;
        if (zaVar instanceof p9) {
            return (p9) zaVar;
        }
        if (!(zaVar instanceof ga)) {
            return null;
        }
        za zaVar2 = ((ga) zaVar).f81585d;
        if (zaVar2 instanceof p9) {
            return (p9) zaVar2;
        }
        return null;
    }

    public final void l0(String str, String str2, String str3, boolean z16, long j16, long j17) {
        if (S()) {
            if (z16) {
                com.tencent.mm.plugin.appbrand.keylogger.w.f(H(), KSProcessWeAppLaunch.stepInjectJSPageScript, str2, j16, j17);
            } else {
                com.tencent.mm.plugin.appbrand.keylogger.w.d(H(), KSProcessWeAppLaunch.stepInjectJSPageScript, "", str2, j16, j17);
            }
            QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(H(), true);
            if (qualitySessionRuntimeB != null) {
                WeAppQualityPageframeInjectStruct weAppQualityPageframeInjectStruct = new WeAppQualityPageframeInjectStruct();
                weAppQualityPageframeInjectStruct.f59717d = weAppQualityPageframeInjectStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
                weAppQualityPageframeInjectStruct.f59718e = weAppQualityPageframeInjectStruct.b("AppId", H(), true);
                weAppQualityPageframeInjectStruct.f59719f = qualitySessionRuntimeB.f83047i;
                int i16 = qualitySessionRuntimeB.f83044f;
                weAppQualityPageframeInjectStruct.f59720g = i16 != 1 ? i16 != 2 ? i16 != 3 ? null : fl.b0.demo : fl.b0.debug : fl.b0.release;
                weAppQualityPageframeInjectStruct.f59721h = qualitySessionRuntimeB.f83045g;
                weAppQualityPageframeInjectStruct.f59722i = j17 - j16;
                weAppQualityPageframeInjectStruct.f59723j = qualitySessionRuntimeB.f83046h;
                weAppQualityPageframeInjectStruct.f59724k = j16;
                weAppQualityPageframeInjectStruct.f59725l = j17;
                weAppQualityPageframeInjectStruct.f59726m = weAppQualityPageframeInjectStruct.b("package", str, true);
                weAppQualityPageframeInjectStruct.f59727n = com.tencent.mm.sdk.platformtools.x8.q1(Integer.valueOf(str3.length()));
                weAppQualityPageframeInjectStruct.f59728o = (str3.startsWith("//XWEB_SCRIPT:") && ((HashSet) this.H).contains(str2)) ? 1L : 0L;
                com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
                weAppQualityPageframeInjectStruct.f59729p = hVar.e((h7) F());
                weAppQualityPageframeInjectStruct.f59730q = weAppQualityPageframeInjectStruct.b("engineVersion", hVar.d() + "", true);
                weAppQualityPageframeInjectStruct.k();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.p0
    public void m(String str, com.tencent.luggage.sdk.jsapi.component.n[] nVarArr, boolean[] zArr, Object[] objArr, long j16, long j17) {
        boolean z16;
        if (TextUtils.isEmpty(str)) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (TextUtils.isEmpty(str) || nVarArr.length == 0 || zArr.length == 0) {
            return;
        }
        int length = nVarArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                z16 = true;
                break;
            } else {
                if (nVarArr[i16] != null) {
                    z16 = false;
                    break;
                }
                i16++;
            }
        }
        if (z16) {
            return;
        }
        long j18 = 0;
        for (com.tencent.luggage.sdk.jsapi.component.n nVar : nVarArr) {
            if (nVar != null) {
                j18 += nVar.f28884k;
            }
        }
        com.tencent.mm.plugin.appbrand.k6 k6VarJ = J();
        fl.b0 b0Var = null;
        QualitySessionRuntime qualitySessionRuntimeA = k6VarJ == null ? null : com.tencent.mm.plugin.appbrand.report.quality.c.a(k6VarJ);
        if (qualitySessionRuntimeA != null) {
            WeAppQualityPageframeInjectStruct weAppQualityPageframeInjectStruct = new WeAppQualityPageframeInjectStruct();
            weAppQualityPageframeInjectStruct.f59717d = weAppQualityPageframeInjectStruct.b("InstanceId", qualitySessionRuntimeA.f83042d, true);
            weAppQualityPageframeInjectStruct.f59718e = weAppQualityPageframeInjectStruct.b("AppId", H(), true);
            weAppQualityPageframeInjectStruct.f59719f = qualitySessionRuntimeA.f83047i;
            int i17 = qualitySessionRuntimeA.f83044f;
            if (i17 == 1) {
                b0Var = fl.b0.release;
            } else if (i17 == 2) {
                b0Var = fl.b0.debug;
            } else if (i17 == 3) {
                b0Var = fl.b0.demo;
            }
            weAppQualityPageframeInjectStruct.f59720g = b0Var;
            weAppQualityPageframeInjectStruct.f59721h = qualitySessionRuntimeA.f83045g;
            weAppQualityPageframeInjectStruct.f59722i = j17 - j16;
            weAppQualityPageframeInjectStruct.f59723j = qualitySessionRuntimeA.f83046h;
            weAppQualityPageframeInjectStruct.f59724k = j16;
            weAppQualityPageframeInjectStruct.f59725l = j17;
            weAppQualityPageframeInjectStruct.f59727n = j18;
            weAppQualityPageframeInjectStruct.f59728o = 0L;
            com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
            weAppQualityPageframeInjectStruct.f59729p = hVar.e((h7) F());
            weAppQualityPageframeInjectStruct.f59730q = weAppQualityPageframeInjectStruct.b("engineVersion", hVar.d() + "", true);
            weAppQualityPageframeInjectStruct.f59731r = weAppQualityPageframeInjectStruct.b("lazyLoadKey", str, true);
            weAppQualityPageframeInjectStruct.k();
        }
    }

    public final void m0(String str, String str2, long j16, long j17) {
        boolean zO0;
        WeAppQualityLibInjectStruct weAppQualityLibInjectStructG = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.g((com.tencent.mm.plugin.appbrand.y) F());
        weAppQualityLibInjectStructG.p(str);
        weAppQualityLibInjectStructG.f59661p = str2.length();
        weAppQualityLibInjectStructG.f59663r = (str2.startsWith("//XWEB_SCRIPT:") && ((HashSet) this.H).contains(str)) ? 1L : 0L;
        com.tencent.mm.plugin.appbrand.service.c0 c0VarC1 = ((h7) F()).c1();
        if (c0VarC1 == null) {
            zO0 = false;
        } else {
            zO0 = c0VarC1.O0();
            if (!zO0) {
                zO0 = true;
            }
        }
        weAppQualityLibInjectStructG.f59664s = zO0 ? 1L : 0L;
        weAppQualityLibInjectStructG.f59656k = j16;
        weAppQualityLibInjectStructG.f59657l = j17;
        weAppQualityLibInjectStructG.f59654i = j17 - j16;
        weAppQualityLibInjectStructG.k();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void o() {
        super.o();
        HalfScreenConfig halfScreenConfig = J().a0().D1;
        if (halfScreenConfig.c()) {
            za zaVar = this.f81318g;
            if (halfScreenConfig.f72940h) {
                zaVar.setBackgroundColor(-1);
            }
            p9 p9VarK0 = k0();
            if (p9VarK0 instanceof x) {
                if (!halfScreenConfig.f72943n) {
                    ((x) p9VarK0).setFixSizeEnable(false);
                    return;
                }
                x xVar = (x) p9VarK0;
                xVar.setFixSizeEnable(true);
                xVar.setContentsMaxVisibleHeightProvider(new d7(this, halfScreenConfig));
                WeakHashMap weakHashMap = g4.o1.f235921a;
                gb1.e eVar = xVar.f82128J;
                if (g4.a1.c(eVar)) {
                    gb1.e.b(xVar.f82128J, 0, 0, false, false, 15, null);
                }
                eVar.requestLayout();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.a, db1.d
    public Map p() {
        return (Map) je.g.a("AppBrandPageViewRendererWC.onCreateJsApiPool()", new y6(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a, com.tencent.luggage.sdk.jsapi.component.a
    public final Object s(Class cls) {
        if (db1.f.class != cls) {
            return super.s(cls);
        }
        db1.f fVar = (db1.f) super.s(db1.f.class);
        if (fVar == null) {
            return null;
        }
        if (this.f81524J == null) {
            this.f81524J = new la(fVar);
        }
        h7 h7Var = (h7) F();
        Objects.requireNonNull(h7Var);
        this.f81524J.m(h7Var.f2());
        return cls.cast(this.f81524J);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a, yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void x() {
        if (com.tencent.mm.plugin.appbrand.jsruntime.m1.e((p5) F())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewRendererWC", "page initNativeTransServiceId", null);
            com.tencent.mm.plugin.appbrand.jsruntime.m1.b(((h7) F()).getF139120e(), ((h7) F()).c1().hashCode(), ((h7) F()).getComponentId(), H());
        }
        super.x();
        s(db1.f.class);
        ((wc) this.f81318g).O(new c7(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.pc, com.tencent.mm.plugin.appbrand.page.a, com.tencent.mm.plugin.appbrand.page.w6
    public void z() {
        super.z();
        com.tencent.mm.plugin.appbrand.performance.h.d(J(), 203, System.currentTimeMillis() - this.G);
        com.tencent.mm.plugin.appbrand.performance.m.e(H(), "Native", "PageLoad", "X", this.G, System.currentTimeMillis(), "");
    }
}
