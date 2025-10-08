package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandCloseReasonStruct;
import com.tencent.mm.autogen.mmdata.rpt.WAFrameworkErrorReportStruct;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.ui.AppBrandPluginUI;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.oj;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes8.dex */
public class AppBrandRuntimeContainerWC extends ge.l {
    public static final SparseIntArray B;
    public static final Class[] C;
    public int A;

    static {
        com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.h hVar = com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.h.f80690a;
        Set set = m8.f80800a;
        synchronized (set) {
            ((HashSet) set).add(hVar);
        }
        B = new SparseIntArray();
        C = new Class[]{com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.t.class};
    }

    public AppBrandRuntimeContainerWC(com.tencent.mm.plugin.appbrand.task.z0 z0Var) {
        super(z0Var, k6.class);
        this.A = 0;
        int i16 = Build.VERSION.SDK_INT;
        if (oj.k(this.f82549d)) {
            Activity activityR = r();
            View decorView = r().getWindow().getDecorView();
            int i17 = com.tencent.mm.plugin.appbrand.widget.n0.f86510e;
            if (decorView != null && activityR != null) {
                com.tencent.mm.plugin.appbrand.widget.n0 n0Var = new com.tencent.mm.plugin.appbrand.widget.n0();
                View decorView2 = activityR.getWindow().getDecorView();
                decorView.setBackground(n0Var);
                com.tencent.mm.plugin.appbrand.widget.m0 m0Var = new com.tencent.mm.plugin.appbrand.widget.m0(n0Var, decorView2);
                if (decorView2 == decorView) {
                    ck.c(activityR, true).a(m0Var);
                } else {
                    decorView.setOnApplyWindowInsetsListener(m0Var);
                }
                n0Var.f86514d = activityR.getWindow().getNavigationBarColor();
            }
        }
        if (i16 >= 26) {
            this.f70513q.setOnSystemUiVisibilityChangeListener(new k5(this));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer
    public AppBrandRuntime B(AppBrandInitConfig appBrandInitConfig) {
        return (ge.n) je.g.a("AppBrandRuntimeProfile|createRuntime-" + appBrandInitConfig.f72848d, new m5(this, appBrandInitConfig));
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer
    public boolean F(AppBrandRuntime appBrandRuntime) {
        ge.n nVar = (ge.n) getActiveRuntime();
        if (nVar instanceof k6) {
            HalfScreenConfig halfScreenConfig = ((k6) nVar).a0().D1;
            if (halfScreenConfig.c()) {
                if (halfScreenConfig.D == h21.e2.f258156e) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer
    public void G(AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, AppBrandInitConfig appBrandInitConfig) {
        AppBrandRuntime appBrandRuntime3 = (ge.n) appBrandRuntime;
        ge.n nVar = (ge.n) appBrandRuntime2;
        if (appBrandRuntime3 != null) {
            x0.g(appBrandRuntime3.f70470m, w0.LAUNCH_MINI_PROGRAM);
        }
        if (AppBrandRuntimeWCAccessible.b(appBrandInitConfig)) {
            W((k6) nVar);
        }
        a0(appBrandInitConfig);
        int iIndexOf = new LinkedList(this.f70514r).indexOf(nVar);
        if (iIndexOf > 0) {
            LinkedList linkedList = new LinkedList();
            ListIterator listIterator = new LinkedList(this.f70514r).listIterator(iIndexOf);
            while (listIterator.hasPrevious()) {
                ge.n nVar2 = (ge.n) listIterator.previous();
                if (nVar2 != nVar && nVar2 != appBrandRuntime3 && AppBrandRuntimeWCAccessible.e(nVar2)) {
                    linkedList.add(nVar2);
                }
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                AppBrandRuntime appBrandRuntime4 = (AppBrandRuntime) it.next();
                appBrandRuntime4.f70469l1 = false;
                k(appBrandRuntime4);
                n(appBrandRuntime4);
            }
        }
        super.G(appBrandRuntime3, nVar, appBrandInitConfig);
        if (nVar.f70464e == this) {
            com.tencent.mm.plugin.appbrand.report.y2.f83335a.e((AppBrandInitConfigWC) appBrandInitConfig);
        }
        if (appBrandRuntime3 != null) {
            ((com.tencent.mm.plugin.appbrand.ui.t8) ((com.tencent.mm.plugin.appbrand.ui.bd) uc.f.a(com.tencent.mm.plugin.appbrand.ui.bd.class))).m(nVar, new n5(this, nVar), appBrandRuntime3, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer
    public void H(AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, AppBrandInitConfig appBrandInitConfig) {
        AppBrandRuntime appBrandRuntime3 = (ge.n) appBrandRuntime;
        ge.n nVar = (ge.n) appBrandRuntime2;
        if (appBrandRuntime3 != null) {
            x0.g(appBrandRuntime3.f70470m, w0.LAUNCH_MINI_PROGRAM);
        }
        if (appBrandRuntime3 == null || !com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.o0.a((k6) appBrandRuntime3, (k6) nVar, (AppBrandInitConfigWC) appBrandInitConfig)) {
            AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) appBrandInitConfig;
            appBrandInitConfigWC.Y1 = true;
            if (AppBrandRuntimeWCAccessible.b(appBrandInitConfig)) {
                W(null);
            }
            a0(appBrandInitConfig);
            U();
            if (AppBrandRuntimeWCAccessible.b(appBrandInitConfig) && !d31.m.a()) {
                LinkedHashMap linkedHashMap = l.f79339a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBridge", "clearRunningGames(exclude:%s)", nVar.f70470m);
                LinkedList linkedList = new LinkedList();
                LinkedHashMap linkedHashMap2 = l.f79340b;
                synchronized (linkedHashMap2) {
                    for (k6 k6Var : linkedHashMap2.values()) {
                        if (k6Var != null && k6Var.L1() && k6Var != nVar) {
                            linkedList.add(k6Var);
                        }
                    }
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ((k6) it.next()).e2();
                }
            }
            if (nVar.o0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainerWC", "loadNew(), runtime[%s] initialized, should be persistent, use loadExisted() instead", nVar.f70470m);
                super.G(appBrandRuntime3, nVar, appBrandInitConfig);
                com.tencent.mm.plugin.appbrand.weishi.c.a(nVar);
                if (nVar.f70464e == this) {
                    com.tencent.mm.plugin.appbrand.report.y2.f83335a.e(appBrandInitConfigWC);
                }
            } else {
                super.H(appBrandRuntime3, nVar, appBrandInitConfig);
                if (nVar.f70464e == this) {
                    com.tencent.mm.plugin.appbrand.report.y2.f83335a.c(appBrandInitConfigWC);
                    if (appBrandRuntime3 != null) {
                        y5.a(1, appBrandInitConfigWC);
                    }
                }
            }
            Z();
            if (appBrandRuntime3 != null) {
                ((com.tencent.mm.plugin.appbrand.ui.t8) ((com.tencent.mm.plugin.appbrand.ui.bd) uc.f.a(com.tencent.mm.plugin.appbrand.ui.bd.class))).m(nVar, new l5(this, nVar), appBrandRuntime3, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer
    public void I() {
        super.I();
        k6 k6Var = (k6) getActiveRuntime();
        if (k6Var != null) {
            W(k6Var);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer
    public void J(AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, Runnable runnable) {
        p5 p5Var = new p5(this, runnable, appBrandRuntime, appBrandRuntime2);
        if (((k6) appBrandRuntime2).f79177y2.a(appBrandRuntime2, true, p5Var)) {
            return;
        }
        p5Var.run();
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer
    public void O(Exception exc) {
        QualitySessionRuntime qualitySessionRuntimeA;
        AppBrandRuntime activeRuntime = getActiveRuntime();
        if (activeRuntime == null || (qualitySessionRuntimeA = com.tencent.mm.plugin.appbrand.report.quality.c.a(activeRuntime)) == null) {
            return;
        }
        String str = ((AppBrandInitConfigLU) activeRuntime.a0()).f28810x;
        AppBrandStatObject appBrandStatObject = ((AppBrandInitConfigLU) activeRuntime.a0()).R1;
        int i16 = ((AppBrandInitConfigLU) activeRuntime.a0()).L;
        ICommLibReader iCommLibReaderL2 = ((k6) activeRuntime).l2(false);
        WAFrameworkErrorReportStruct wAFrameworkErrorReportStruct = new WAFrameworkErrorReportStruct();
        wAFrameworkErrorReportStruct.f59015d = wAFrameworkErrorReportStruct.b("InstanceId", qualitySessionRuntimeA.f83042d, true);
        wAFrameworkErrorReportStruct.f59016e = wAFrameworkErrorReportStruct.b("Appid", activeRuntime.f70470m, true);
        wAFrameworkErrorReportStruct.f59017f = wAFrameworkErrorReportStruct.b("Username", str, true);
        wAFrameworkErrorReportStruct.f59018g = qualitySessionRuntimeA.f83045g;
        wAFrameworkErrorReportStruct.f59019h = appBrandStatObject.f82713f;
        wAFrameworkErrorReportStruct.f59020i = wAFrameworkErrorReportStruct.b("SceneNote", ym5.l.s(appBrandStatObject.f82714g, 1024), true);
        wAFrameworkErrorReportStruct.f59021j = i16;
        wAFrameworkErrorReportStruct.f59022k = wAFrameworkErrorReportStruct.b("PublibVersionStr", iCommLibReaderL2 == null ? "" : iCommLibReaderL2.Z0(), true);
        wAFrameworkErrorReportStruct.f59023l = wAFrameworkErrorReportStruct.b("NetworkType", com.tencent.mm.plugin.appbrand.report.n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a), true);
        wAFrameworkErrorReportStruct.f59024m = wAFrameworkErrorReportStruct.b("ErrorStack", eo.r0.a(Log.getStackTraceString(exc)), true);
        wAFrameworkErrorReportStruct.f59025n = System.currentTimeMillis();
        wAFrameworkErrorReportStruct.k();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0047  */
    @Override // ge.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean T() {
        /*
            r7 = this;
            int r0 = r7.getStackSize()
            r1 = 0
            if (r0 > 0) goto L5d
            android.app.Activity r0 = r7.r()
            boolean r2 = r0 instanceof com.tencent.mm.plugin.appbrand.ui.AppBrandUI
            r3 = 1
            if (r2 == 0) goto L47
            r2 = r0
            com.tencent.mm.plugin.appbrand.ui.AppBrandUI r2 = (com.tencent.mm.plugin.appbrand.ui.AppBrandUI) r2
            boolean r2 = r2.w7()
            if (r2 == 0) goto L21
            boolean r2 = r0.isTaskRoot()
            if (r2 == 0) goto L21
            r2 = r3
            goto L22
        L21:
            r2 = r1
        L22:
            if (r2 != 0) goto L25
            goto L47
        L25:
            int r2 = r0.getTaskId()
            int r0 = r0.hashCode()
            r4 = r1
        L2e:
            android.util.SparseIntArray r5 = com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC.B
            int r6 = r5.size()
            if (r4 >= r6) goto L47
            int r6 = r5.keyAt(r4)
            int r5 = r5.valueAt(r4)
            if (r5 != r2) goto L44
            if (r6 == r0) goto L44
            r0 = r3
            goto L48
        L44:
            int r4 = r4 + 1
            goto L2e
        L47:
            r0 = r1
        L48:
            if (r0 == 0) goto L4d
            r7.U()     // Catch: java.lang.Throwable -> L56
        L4d:
            r7.V(r1)     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L55
            r7.Z()
        L55:
            return r3
        L56:
            r1 = move-exception
            if (r0 == 0) goto L5c
            r7.Z()
        L5c:
            throw r1
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC.T():boolean");
    }

    public final void U() {
        int i16 = this.A;
        int i17 = i16 + 1;
        this.A = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainerWC", "addSkipCloseActivityOnceFlagRef for activity:%d, %d -> %d", Integer.valueOf(r() != null ? r().hashCode() : 0), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public void V(final boolean z16) {
        if (this.A > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainerWC", "closeActivity(%b), mSkipCloseActivityOnceFlag:%d", Boolean.valueOf(z16), Integer.valueOf(this.A));
            return;
        }
        final ge.n nVar = (ge.n) getActiveRuntime();
        final Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC$$a
            @Override // java.lang.Runnable
            public final void run() {
                SparseIntArray sparseIntArray = AppBrandRuntimeContainerWC.B;
                AppBrandRuntimeContainerWC appBrandRuntimeContainerWC = this.f70525d;
                Activity activityR = appBrandRuntimeContainerWC.r();
                if (activityR != null && !activityR.isFinishing()) {
                    boolean zW7 = ((com.tencent.mm.plugin.appbrand.ui.a8) appBrandRuntimeContainerWC.f70516t).f84283a.w7();
                    int stackSize = appBrandRuntimeContainerWC.getStackSize();
                    AppBrandInitConfigLU appBrandInitConfigLUA0 = stackSize > 0 ? ((ge.n) appBrandRuntimeContainerWC.getActiveRuntime()).a0() : null;
                    if (zW7 && z16) {
                        activityR.moveTaskToBack(true);
                    } else {
                        activityR.finish();
                    }
                    if (stackSize <= 0) {
                        activityR.overridePendingTransition(0, 0);
                    } else {
                        ((com.tencent.mm.plugin.appbrand.ui.t8) ((com.tencent.mm.plugin.appbrand.ui.bd) uc.f.a(com.tencent.mm.plugin.appbrand.ui.bd.class))).j(activityR, appBrandInitConfigLUA0);
                    }
                }
                if ((appBrandRuntimeContainerWC.r() instanceof AppBrandPluginUI) && appBrandRuntimeContainerWC.r().isFinishing()) {
                    ge.n nVar2 = nVar;
                    if (nVar2 != null) {
                        try {
                            if (!nVar2.d0().getCurrentPage().R) {
                                return;
                            }
                        } catch (NullPointerException e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandRuntimeContainerWC", e16, "closeActivity", new Object[0]);
                            return;
                        }
                    }
                    appBrandRuntimeContainerWC.r().overridePendingTransition(0, 0);
                }
            }
        };
        Activity activityR = r();
        boolean z17 = false;
        if (nVar != null && nVar.a0().m() == h21.e3.DISABLED) {
            if (activityR instanceof AppBrandUI) {
                AppBrandUI appBrandUI = (AppBrandUI) r();
                Objects.requireNonNull(appBrandUI);
                z17 = !appBrandUI.l7();
            } else if (activityR != null) {
                z17 = true;
            }
        }
        if (!z17) {
            runnable.run();
        } else {
            Objects.requireNonNull(activityR);
            tw4.f.c(activityR, new tw4.d() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC$$b
                @Override // tw4.d
                public final void onComplete(boolean z18) {
                    SparseIntArray sparseIntArray = AppBrandRuntimeContainerWC.B;
                    runnable.run();
                }
            });
        }
    }

    public void W(k6 k6Var) {
        if (r() instanceof AppBrandPluginUI) {
            if (k6Var == null ? ((Boolean) d31.r.f207732c.e()).booleanValue() : k6Var.L1() && (k6Var.O2 || ((Boolean) d31.r.f207732c.e()).booleanValue())) {
                tw4.f.b(r());
            }
        }
    }

    public void X(WindowManager.LayoutParams layoutParams) {
        if (r() == null || r().getWindow() == null) {
            return;
        }
        View decorView = r().getWindow().getDecorView();
        if ((decorView.getWindowSystemUiVisibility() & 2) == 0) {
            Drawable background = decorView.getBackground();
            if (background instanceof com.tencent.mm.plugin.appbrand.widget.n0) {
                com.tencent.mm.plugin.appbrand.widget.n0 n0Var = (com.tencent.mm.plugin.appbrand.widget.n0) background;
                int navigationBarColor = r().getWindow().getNavigationBarColor();
                boolean z16 = navigationBarColor != n0Var.f86514d;
                n0Var.f86514d = navigationBarColor;
                if (z16) {
                    n0Var.invalidateSelf();
                }
            }
        }
    }

    public void Y(Configuration configuration) {
        c0(configuration);
        com.tencent.mm.sdk.platformtools.x3.h(new q5(this, configuration));
        LinkedList linkedList = this.f70514r;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((AppBrandRuntime) it.next()).B0(configuration);
            }
        }
    }

    public final void Z() {
        int i16 = this.A;
        int i17 = i16 - 1;
        this.A = i17;
        if (i17 < 0) {
            this.A = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainerWC", "removeSkipCloseActivityOnceFlagRef for activity:%d, %d -> %d", Integer.valueOf(r() != null ? r().hashCode() : 0), Integer.valueOf(i16), Integer.valueOf(this.A));
    }

    public final void a0(AppBrandInitConfig appBrandInitConfig) {
        if (appBrandInitConfig == null) {
            return;
        }
        boolean z16 = (appBrandInitConfig instanceof AppBrandInitConfigLU) && ((AppBrandInitConfigLU) appBrandInitConfig).k();
        FrameLayout frameLayout = this.f70513q;
        com.tencent.mm.plugin.appbrand.widget.input.t3 t3VarY = z16 ? com.tencent.mm.plugin.appbrand.widget.input.t3.y(frameLayout) : pd.d.N(frameLayout);
        if (t3VarY != null && (t3VarY.getParent() instanceof ViewGroup)) {
            t3VarY.z();
            ((ViewGroup) t3VarY.getParent()).removeView(t3VarY);
        }
        if (z16) {
            return;
        }
        try {
            Activity activityR = r();
            Objects.requireNonNull(activityR);
            activityR.getWindow().setSoftInputMode(16);
            Activity activityR2 = r();
            LinkedList linkedList = com.tencent.mm.plugin.appbrand.widget.input.g1.f86191u;
            he1.a onLayoutListener = ((com.tencent.mm.plugin.appbrand.widget.input.g1) activityR2.findViewById(R.id.a0o)).getOnLayoutListener();
            if (onLayoutListener instanceof com.tencent.mm.plugin.appbrand.widget.input.k2) {
                ((com.tencent.mm.plugin.appbrand.widget.input.k2) onLayoutListener).i(1);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeContainerWC", "removeUnmatchedSoftInputPanel, fix SoftInputMode for MiniProgram, get exception:%s", e16);
        }
    }

    public void b0() {
        com.tencent.mm.plugin.appbrand.report.model.t0 t0Var;
        long jLongValue;
        Iterator it = new LinkedList(this.f70514r).iterator();
        while (it.hasNext()) {
            ge.n nVar = (ge.n) it.next();
            if ((nVar instanceof k6) && (t0Var = ((k6) nVar).B2) != null) {
                AppBrandCloseReasonStruct appBrandCloseReasonStruct = new AppBrandCloseReasonStruct();
                Long l16 = t0Var.f83015a;
                appBrandCloseReasonStruct.f52463e = l16 != null ? l16.longValue() : -1L;
                appBrandCloseReasonStruct.f52462d = appBrandCloseReasonStruct.b("appId", t0Var.f83016b, true);
                appBrandCloseReasonStruct.f52466h = appBrandCloseReasonStruct.b("flags", com.tencent.mm.plugin.appbrand.report.quality.b.f83064a.a(), true);
                appBrandCloseReasonStruct.f52465g = 2L;
                appBrandCloseReasonStruct.f52467i = appBrandCloseReasonStruct.b("sessionId", t0Var.f83017c, true);
                if (t0Var.f83018d == null) {
                    jLongValue = 0;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Long l17 = t0Var.f83018d;
                    kotlin.jvm.internal.o.d(l17);
                    jLongValue = jCurrentTimeMillis - l17.longValue();
                }
                appBrandCloseReasonStruct.f52464f = jLongValue;
                appBrandCloseReasonStruct.n();
                appBrandCloseReasonStruct.k();
            }
        }
    }

    public final void c0(Configuration configuration) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        configuration.uiMode &= -49;
        if (oj.C()) {
            configuration.uiMode |= 32;
        } else {
            configuration.uiMode |= 16;
        }
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().updateConfiguration(configuration, com.tencent.mm.sdk.platformtools.a3.f181964e.getDisplayMetrics());
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00b2 A[Catch: OutOfMemoryError -> 0x00ec, NullPointerException | OutOfMemoryError -> 0x00ee, TryCatch #2 {NullPointerException | OutOfMemoryError -> 0x00ee, blocks: (B:98:0x006e, B:100:0x007a, B:102:0x0086, B:109:0x009d, B:111:0x00a3, B:113:0x00b2, B:115:0x00bf), top: B:137:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d0(com.tencent.mm.plugin.appbrand.r5 r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainerWC.d0(com.tencent.mm.plugin.appbrand.r5, boolean):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.r0, com.tencent.mm.plugin.appbrand.xb
    public Context h() {
        return com.tencent.mm.plugin.appbrand.ui.y6.b(r());
    }

    @Override // com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer, com.tencent.mm.plugin.appbrand.platform.window.activity.r0, nb1.g
    public void q6(int i16, AppBrandRuntime appBrandRuntime) {
        super.q6(i16, appBrandRuntime);
        if (!((k6) appBrandRuntime).a0().D1.c()) {
            if (r() instanceof AppBrandPluginUI) {
                tw4.f.b(r());
            }
        } else {
            try {
                if (i(appBrandRuntime) == null) {
                    tw4.f.c(r(), null);
                }
            } catch (IllegalAccessError unused) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.r0, nb1.g
    public void setWindowDescription(nb1.d dVar) {
        Activity activityR = r();
        if (activityR != null && (activityR instanceof AppBrandUI) && ((AppBrandUI) activityR).w7()) {
            super.setWindowDescription(dVar);
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "AppBrandRuntimeContainerWC@%d(%s)", Integer.valueOf(hashCode()), r());
    }
}
