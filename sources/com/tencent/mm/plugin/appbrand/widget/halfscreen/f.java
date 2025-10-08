package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.platform.window.WxaWindowLayoutParams;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.nk;
import h21.e2;
import h21.w2;

/* loaded from: classes8.dex */
public class f implements ge.p, nb1.p {
    public static final b Companion = new b(null);
    private static final String TAG = "MicroMsg.AppBrandHalfWindowLayoutManager";
    private final nb1.g baseWindow;
    private ge.g centerInsideManager;
    private int currentWindowStableInsetBottom;
    private int currentWindowStableInsetRight;
    private boolean isMonitorWindowInsets;
    private int lastOrientation;
    private final oh5.g onApplyWindowInsetsListener$delegate;

    /* renamed from: rt */
    private final k6 f85910rt;
    private volatile boolean setupGestureController;
    private final boolean shouldUseCenterPopStyle;
    private n0 wxaHalfScreenEmptyAreaClickHandler;

    public f(k6 rt5, nb1.g baseWindow) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(baseWindow, "baseWindow");
        this.f85910rt = rt5;
        this.baseWindow = baseWindow;
        this.wxaHalfScreenEmptyAreaClickHandler = new n0(rt5);
        boolean zA = Companion.a(rt5.a0().D1.D);
        this.shouldUseCenterPopStyle = zA;
        if (zA) {
            this.centerInsideManager = new a(this, rt5);
        }
        this.onApplyWindowInsetsListener$delegate = oh5.h.b(oh5.i.f319905f, new e(this));
    }

    private final void configGesture(HalfScreenConfig halfScreenConfig) {
        Activity activityU = this.f85910rt.U();
        kotlin.jvm.internal.o.d(activityU);
        boolean z16 = activityU.getResources().getConfiguration().orientation == 2;
        com.tencent.mm.plugin.appbrand.widget.f0 f0Var = this.f85910rt.f79175w2.f85928d;
        if (f0Var != null) {
            f0Var.v(!z16 && halfScreenConfig.f72943n, !z16 && halfScreenConfig.f72948s, halfScreenConfig.f72935J, halfScreenConfig.L, halfScreenConfig.N, halfScreenConfig.W);
        }
    }

    private final void configHalfScreenConfig(AppBrandInitConfigWC appBrandInitConfigWC, c cVar) {
        WxaWindowLayoutParams wxaWindowLayoutParams;
        HalfScreenConfig halfScreenConfig = appBrandInitConfigWC.D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        boolean z16 = false;
        if (!halfScreenConfig.c()) {
            this.f85910rt.f70478r.setWxaHalfScreenGestureController(null);
            com.tencent.mm.plugin.appbrand.widget.f0 f0Var = this.f85910rt.f79175w2.f85928d;
            if (f0Var != null) {
                f0Var.r();
            }
            j0 j0Var = this.f85910rt.f79175w2;
            j0Var.f85928d = null;
            int i16 = yd1.h.f434876a;
            yd1.h hVar = yd1.f.f434871a;
            j0Var.getClass();
            j0Var.f85929e = hVar;
            this.setupGestureController = false;
            wxaWindowLayoutParams = new WxaWindowLayoutParams(-1, -1);
        } else {
            if (this.f85910rt.U() == null) {
                return;
            }
            Activity activityU = this.f85910rt.U();
            kotlin.jvm.internal.o.d(activityU);
            wxaWindowLayoutParams = makeLayoutParams$default(this, halfScreenConfig, activityU.getResources().getConfiguration().orientation == 2, false, 4, null);
            com.tencent.mm.plugin.appbrand.widget.f0 f0Var2 = this.f85910rt.f79175w2.f85928d;
            if (f0Var2 != null) {
                f0Var2.q(0, -1);
            }
            if (this.f85910rt.f79175w2.z()) {
                if (!this.setupGestureController) {
                    k6 runtime = this.f85910rt;
                    com.tencent.mm.plugin.appbrand.widget.q qVar = runtime.f70478r;
                    kotlin.jvm.internal.o.g(runtime, "runtime");
                    w0 w0Var = new w0(runtime, new u0(runtime), null);
                    this.f85910rt.f79175w2.f85928d = w0Var;
                    qVar.setWxaHalfScreenGestureController(w0Var);
                    this.setupGestureController = true;
                }
                com.tencent.mm.plugin.appbrand.widget.f0 f0Var3 = this.f85910rt.f79175w2.f85928d;
                if (f0Var3 != null) {
                    int i17 = ((FrameLayout.LayoutParams) wxaWindowLayoutParams).height;
                    int iMax = halfScreenConfig.K;
                    if (iMax != -1) {
                        iMax = Math.max(-1, iMax - getHeaderOuterIndicatorHeight(halfScreenConfig));
                    }
                    f0Var3.q(i17, iMax);
                }
                configGesture(halfScreenConfig);
            }
            if (halfScreenConfig.D == e2.f258156e && this.f85910rt.f79175w2.f85929e.type() != yd1.g.f434874f) {
                k6 k6Var = this.f85910rt;
                j0 j0Var2 = k6Var.f79175w2;
                Activity activityU2 = k6Var.U();
                kotlin.jvm.internal.o.d(activityU2);
                yd1.d dVar = new yd1.d(k6Var, activityU2.getResources().getColor(R.color.UN_BW_0_Alpha_0_4));
                j0Var2.getClass();
                j0Var2.f85929e = dVar;
            } else if (halfScreenConfig.D == e2.f258155d && this.f85910rt.f79175w2.f85929e.type() != yd1.g.f434873e) {
                k6 k6Var2 = this.f85910rt;
                j0 j0Var3 = k6Var2.f79175w2;
                yd1.b bVar = new yd1.b(k6Var2, halfScreenConfig.f72951v);
                j0Var3.getClass();
                j0Var3.f85929e = bVar;
            }
            if (cVar != c.f85899d && !halfScreenConfig.f72950u) {
                this.f85910rt.f79175w2.f85929e.a();
            }
            nb1.g gVarK0 = this.f85910rt.k0();
            Activity activityU3 = this.f85910rt.U();
            kotlin.jvm.internal.o.d(activityU3);
            gVarK0.q6(activityU3.getResources().getColor(R.color.a9e), this.f85910rt);
            z16 = true;
        }
        this.f85910rt.k0().G1(wxaWindowLayoutParams, this.f85910rt);
        monitorWindowInsets(z16);
    }

    private final Display defaultDisplay() {
        Activity activityU = this.f85910rt.U();
        kotlin.jvm.internal.o.d(activityU);
        Object systemService = activityU.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return ((WindowManager) systemService).getDefaultDisplay();
    }

    private final int getHeaderOuterIndicatorHeight(HalfScreenConfig halfScreenConfig) {
        if (!this.f85910rt.f79175w2.q()) {
            return 0;
        }
        int i16 = halfScreenConfig.G;
        return i16 > 0 ? i16 : a3.f181964e.getDimensionPixelOffset(R.dimen.d1);
    }

    private final d getOnApplyWindowInsetsListener() {
        return (d) this.onApplyWindowInsetsListener$delegate.getValue();
    }

    private final WxaWindowLayoutParams makeLayoutParams(HalfScreenConfig halfScreenConfig, boolean z16, boolean z17) {
        int iMin;
        int iNavigationBarHeightToConsume;
        int iTryMinusHeaderOuterIndicatorHeight;
        WxaWindowLayoutParams wxaWindowLayoutParams;
        int i16;
        int iMin2;
        int iNavigationBarWidthToConsume;
        if (this.shouldUseCenterPopStyle) {
            return makeLayoutParamsForCenterPop();
        }
        if (z16) {
            int i17 = halfScreenConfig.f72954y;
            int iMin3 = (i17 == -2 || i17 == -1) ? -1 : Math.min(i17, nk.b(a3.f181960a).y);
            if (halfScreenConfig.D == e2.f258156e && iMin3 != -1 && iMin3 != -2) {
                iMin3 -= a3.f181964e.getDimensionPixelOffset(R.dimen.aw);
            }
            if (z17) {
                triggerScreenStatusChange(iMin3 == -1);
            }
            int i18 = halfScreenConfig.f72955z;
            if (i18 == -1 || this.f85910rt.f79175w2.f85931g) {
                i16 = -1;
            } else {
                if (i18 == -2) {
                    iMin2 = (nk.b(a3.f181960a).x * 3) / 4;
                    iNavigationBarWidthToConsume = navigationBarWidthToConsume(halfScreenConfig);
                } else {
                    iMin2 = Math.min(i18, nk.b(a3.f181960a).x);
                    iNavigationBarWidthToConsume = navigationBarWidthToConsume(halfScreenConfig);
                }
                i16 = iMin2 - iNavigationBarWidthToConsume;
            }
            if (iMin3 != -1 && iMin3 != -2 && this.f85910rt.f79175w2.q()) {
                iMin3 = tryMinusHeaderOuterIndicatorHeight(iMin3, halfScreenConfig);
            }
            wxaWindowLayoutParams = new WxaWindowLayoutParams(i16, iMin3);
            ((FrameLayout.LayoutParams) wxaWindowLayoutParams).gravity = 85;
        } else {
            int i19 = halfScreenConfig.f72936d;
            if (i19 == -1) {
                iTryMinusHeaderOuterIndicatorHeight = -1;
            } else {
                if (i19 == -2) {
                    iMin = (nk.b(a3.f181960a).y * 3) / 4;
                    iNavigationBarHeightToConsume = navigationBarHeightToConsume(halfScreenConfig);
                } else {
                    iMin = Math.min(i19, nk.b(a3.f181960a).y);
                    iNavigationBarHeightToConsume = navigationBarHeightToConsume(halfScreenConfig);
                }
                iTryMinusHeaderOuterIndicatorHeight = iMin - iNavigationBarHeightToConsume;
            }
            if (halfScreenConfig.D == e2.f258156e && iTryMinusHeaderOuterIndicatorHeight != -1 && iTryMinusHeaderOuterIndicatorHeight != -2) {
                iTryMinusHeaderOuterIndicatorHeight -= a3.f181964e.getDimensionPixelOffset(R.dimen.aw);
            }
            if (z17) {
                triggerScreenStatusChange(iTryMinusHeaderOuterIndicatorHeight == -1);
            }
            int i26 = halfScreenConfig.f72953x;
            int iMin4 = (i26 == -1 || i26 == -2) ? -1 : Math.min(i26, nk.b(a3.f181960a).x);
            if (iTryMinusHeaderOuterIndicatorHeight != -1 && iTryMinusHeaderOuterIndicatorHeight != -2 && this.f85910rt.f79175w2.q()) {
                iTryMinusHeaderOuterIndicatorHeight = tryMinusHeaderOuterIndicatorHeight(iTryMinusHeaderOuterIndicatorHeight, halfScreenConfig);
            }
            wxaWindowLayoutParams = new WxaWindowLayoutParams(iMin4, iTryMinusHeaderOuterIndicatorHeight);
            ((FrameLayout.LayoutParams) wxaWindowLayoutParams).gravity = 81;
        }
        m2.j(TAG, "[makeLayoutParams] height=[" + ((FrameLayout.LayoutParams) wxaWindowLayoutParams).height + "]  width=[" + ((FrameLayout.LayoutParams) wxaWindowLayoutParams).width + "]  isLandScape=[" + z16 + ']', null);
        return wxaWindowLayoutParams;
    }

    public static /* synthetic */ WxaWindowLayoutParams makeLayoutParams$default(f fVar, HalfScreenConfig halfScreenConfig, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeLayoutParams");
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        return fVar.makeLayoutParams(halfScreenConfig, z16, z17);
    }

    private final WxaWindowLayoutParams makeLayoutParamsForCenterPop() {
        ge.g gVar = this.centerInsideManager;
        kotlin.jvm.internal.o.d(gVar);
        gVar.setSoftOrientation("portrait");
        m2.j(TAG, "wh=%d%d", Integer.valueOf(gVar.getVDisplayMetrics().widthPixels), Integer.valueOf(gVar.getVDisplayMetrics().heightPixels));
        DisplayMetrics vDisplayMetrics = gVar.getVDisplayMetrics();
        WxaWindowLayoutParams wxaWindowLayoutParams = new WxaWindowLayoutParams((int) (vDisplayMetrics.widthPixels * gVar.getScale()), (nk.b(a3.f181960a).y * 3) / 4);
        ((FrameLayout.LayoutParams) wxaWindowLayoutParams).gravity = 81;
        return wxaWindowLayoutParams;
    }

    private final void monitorWindowInsets(boolean z16) {
        Activity activityU = this.f85910rt.U();
        if (!(activityU instanceof Activity)) {
            activityU = null;
        }
        if (activityU == null) {
            m2.s(TAG, "[monitorWindowInsets] runtime context is null!", null);
            return;
        }
        if (!z16) {
            this.isMonitorWindowInsets = false;
            s35.m.b(activityU).f(getOnApplyWindowInsetsListener());
        } else {
            if (this.isMonitorWindowInsets) {
                return;
            }
            this.isMonitorWindowInsets = true;
            WindowInsets windowInsetsB = ck.b(activityU);
            if (windowInsetsB != null) {
                onApplyWindowInsets(windowInsetsB);
            }
            s35.m.b(activityU).d(getOnApplyWindowInsetsListener());
        }
    }

    private final int navigationBarHeightToConsume(HalfScreenConfig halfScreenConfig) {
        if (halfScreenConfig.C) {
            return this.currentWindowStableInsetBottom;
        }
        return 0;
    }

    private final int navigationBarWidthToConsume(HalfScreenConfig halfScreenConfig) {
        if (halfScreenConfig.C) {
            return this.currentWindowStableInsetRight;
        }
        return 0;
    }

    public final void onApplyWindowInsets(WindowInsets windowInsets) {
        boolean z16;
        m2.j(TAG, "onApplyWindowInsets insets=" + windowInsets + ", currentWindowStableInsetBottom=" + this.currentWindowStableInsetBottom, null);
        boolean z17 = true;
        if (this.currentWindowStableInsetBottom != windowInsets.getStableInsetBottom()) {
            this.currentWindowStableInsetBottom = windowInsets.getStableInsetBottom();
            z16 = true;
        } else {
            z16 = false;
        }
        if (this.currentWindowStableInsetRight != windowInsets.getStableInsetRight()) {
            this.currentWindowStableInsetRight = windowInsets.getStableInsetRight();
        } else {
            z17 = z16;
        }
        if (z17) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = this.f85910rt.a0();
            kotlin.jvm.internal.o.f(appBrandInitConfigWCA0, "getInitConfig(...)");
            configHalfScreenConfig(appBrandInitConfigWCA0, c.f85899d);
        }
    }

    public static final boolean shouldUseCenterPopStyle(e2 e2Var) {
        return Companion.a(e2Var);
    }

    private final void triggerScreenStatusChange(boolean z16) {
        ResultReceiver resultReceiver;
        ResultReceiver resultReceiver2;
        boolean z17 = !this.f85910rt.f79175w2.f85931g;
        m2.j(TAG, "triggerScreenStatusChange isFullScreen:%b, lastStateIsFullScreen:%b", Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (z16) {
            WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = this.f85910rt.a0().D1.f72945p;
            if (weAppHalfScreenStatusChangeListener != null && (resultReceiver2 = weAppHalfScreenStatusChangeListener.f72976e) != null) {
                Bundle bundle = new Bundle();
                w2[] w2VarArr = w2.f258406d;
                bundle.putInt("action", 0);
                bundle.putInt("status", 1);
                resultReceiver2.send(0, bundle);
            }
            if (z17) {
                return;
            }
            if (((com.tencent.mm.plugin.appbrand.service.c0) this.f85910rt.f70473p) != null) {
                zd1.d dVar = new zd1.d();
                com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f85910rt.f70473p;
                kotlin.jvm.internal.o.f(c0Var, "getService(...)");
                dVar.x(c0Var, zd1.e.f443557d);
            }
            m2.j(TAG, "triggerScreenStatusChange from half screen to full screen", null);
            return;
        }
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener2 = this.f85910rt.a0().D1.f72945p;
        if (weAppHalfScreenStatusChangeListener2 != null && (resultReceiver = weAppHalfScreenStatusChangeListener2.f72976e) != null) {
            Bundle bundle2 = new Bundle();
            w2[] w2VarArr2 = w2.f258406d;
            bundle2.putInt("action", 0);
            bundle2.putInt("status", 0);
            resultReceiver.send(0, bundle2);
        }
        if (z17) {
            if (((com.tencent.mm.plugin.appbrand.service.c0) this.f85910rt.f70473p) != null) {
                zd1.d dVar2 = new zd1.d();
                com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = (com.tencent.mm.plugin.appbrand.service.c0) this.f85910rt.f70473p;
                kotlin.jvm.internal.o.f(c0Var2, "getService(...)");
                dVar2.x(c0Var2, zd1.e.f443558e);
            }
            m2.j(TAG, "triggerScreenStatusChange from full screen to half screen", null);
        }
    }

    private final int tryMinusHeaderOuterIndicatorHeight(int i16, HalfScreenConfig halfScreenConfig) {
        return i16 - getHeaderOuterIndicatorHeight(halfScreenConfig);
    }

    public void applyWindowConfig(AppBrandInitConfigWC initConfig, c reason) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        kotlin.jvm.internal.o.g(reason, "reason");
        m2.j(TAG, "applyWindowConfig", null);
        configHalfScreenConfig(initConfig, reason);
        j0 j0Var = this.f85910rt.f79175w2;
        com.tencent.mm.plugin.appbrand.widget.f0 f0Var = j0Var.f85928d;
        if (f0Var != null) {
            f0Var.u(this.wxaHalfScreenEmptyAreaClickHandler);
        }
        j0Var.o();
    }

    @Override // nb1.p
    public nb1.k createFullscreenHandler(nb1.i iVar) {
        nb1.k kVarCreateFullscreenHandler = this.baseWindow.createFullscreenHandler(iVar);
        kotlin.jvm.internal.o.f(kVarCreateFullscreenHandler, "createFullscreenHandler(...)");
        return kVarCreateFullscreenHandler;
    }

    @Override // nb1.p
    public boolean forceLightMode() {
        HalfScreenConfig halfScreenConfig = this.f85910rt.a0().D1;
        return halfScreenConfig.f72940h & halfScreenConfig.c();
    }

    @Override // nb1.p
    public nb1.n getOrientationHandler() {
        if (this.shouldUseCenterPopStyle) {
            nb1.g gVarK0 = this.f85910rt.k0();
            kotlin.jvm.internal.o.f(gVarK0, "getWindowAndroid(...)");
            return new pb1.b(gVarK0);
        }
        nb1.n orientationHandler = this.baseWindow.getOrientationHandler();
        kotlin.jvm.internal.o.f(orientationHandler, "getOrientationHandler(...)");
        return orientationHandler;
    }

    @Override // nb1.p
    public float getScale() {
        return this.baseWindow.getScale();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001f  */
    @Override // nb1.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public nb1.f getStatusBar() {
        /*
            r4 = this;
            com.tencent.mm.plugin.appbrand.k6 r0 = r4.f85910rt
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r0 = r0.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r0 = r0.D1
            boolean r1 = r0.c()
            r2 = 0
            if (r1 == 0) goto L1f
            boolean r1 = r0.f72943n
            r3 = 1
            if (r1 != 0) goto L1b
            int r0 = r0.f72936d
            r1 = -1
            if (r0 != r1) goto L1b
            r0 = r3
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 != 0) goto L1f
            goto L20
        L1f:
            r3 = r2
        L20:
            if (r3 == 0) goto L2e
            nb1.f r0 = new nb1.f
            r0.<init>()
            r0.f309620a = r2
            r1 = 8
            r0.f309621b = r1
            goto L34
        L2e:
            nb1.g r0 = r4.baseWindow
            nb1.f r0 = r0.getStatusBar()
        L34:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.f.getStatusBar():nb1.f");
    }

    @Override // nb1.p
    public DisplayMetrics getVDisplayMetrics() {
        Display displayDefaultDisplay;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            if (eo.h.c(30)) {
                Activity activityU = this.f85910rt.U();
                kotlin.jvm.internal.o.d(activityU);
                displayDefaultDisplay = activityU.getDisplay();
                if (displayDefaultDisplay == null) {
                    displayDefaultDisplay = defaultDisplay();
                }
            } else {
                displayDefaultDisplay = defaultDisplay();
            }
        } catch (Throwable unused) {
            displayDefaultDisplay = defaultDisplay();
        }
        kotlin.jvm.internal.o.d(displayDefaultDisplay);
        displayDefaultDisplay.getRealMetrics(displayMetrics);
        if (this.f85910rt.a0().D1.c()) {
            displayMetrics.widthPixels = this.f85910rt.f70478r.getMeasuredWidth();
            displayMetrics.heightPixels = this.f85910rt.f70478r.getMeasuredHeight();
        }
        return displayMetrics;
    }

    @Override // nb1.p
    public boolean isLargeScreenWindow() {
        return this.baseWindow.isLargeScreenWindow();
    }

    @Override // ge.p
    public void onAppConfigGot(h21.r appConfig) {
        kotlin.jvm.internal.o.g(appConfig, "appConfig");
        ge.g gVar = this.centerInsideManager;
        if (gVar != null) {
            gVar.onAppConfigGot(appConfig);
        }
        m2.j(TAG, "onAppConfigGot", null);
    }

    @Override // ge.p
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        m2.j(TAG, "onConfigurationChanged  new[" + newConfig.orientation + "]  last[" + this.lastOrientation + ']', null);
        ge.g gVar = this.centerInsideManager;
        if (gVar != null) {
            gVar.onConfigurationChanged(newConfig);
        }
        if (newConfig.orientation == this.lastOrientation) {
            return;
        }
        if (this.f85910rt.t0()) {
            int i16 = newConfig.orientation;
            boolean z16 = false;
            if (i16 != 1 && i16 == 2) {
                z16 = true;
            }
            nb1.g gVarK0 = this.f85910rt.k0();
            HalfScreenConfig halfScreenConfig = this.f85910rt.a0().D1;
            kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
            gVarK0.G1(makeLayoutParams(halfScreenConfig, z16, true), this.f85910rt);
            HalfScreenConfig halfScreenConfig2 = this.f85910rt.a0().D1;
            kotlin.jvm.internal.o.f(halfScreenConfig2, "halfScreenConfig");
            configGesture(halfScreenConfig2);
        }
        this.lastOrientation = newConfig.orientation;
    }

    @Override // nb1.p
    public void setSoftOrientation(String str) {
        this.baseWindow.setSoftOrientation(str);
    }

    @Override // nb1.p
    public boolean shouldInLargeScreenCompatMode() {
        return this.shouldUseCenterPopStyle;
    }

    @Override // ge.p
    public void init(AppBrandInitConfigWC initConfig) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        ge.g gVar = this.centerInsideManager;
        if (gVar != null) {
            gVar.init(initConfig);
        }
        applyWindowConfig(initConfig, c.f85901f);
    }

    @Override // ge.p
    public void onInitConfigUpdated(AppBrandInitConfigWC initConfig) {
        u2 currentPage;
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        m2.j(TAG, "onInitConfigUpdated", null);
        ge.g gVar = this.centerInsideManager;
        if (gVar != null) {
            gVar.onInitConfigUpdated(initConfig);
        }
        applyWindowConfig(initConfig, c.f85900e);
        l5 l5VarD0 = this.f85910rt.d0();
        p5 currentPageView = (l5VarD0 == null || (currentPage = l5VarD0.getCurrentPage()) == null) ? null : currentPage.getCurrentPageView();
        if (currentPageView != null) {
            j0 j0Var = this.f85910rt.f79175w2;
            kotlin.jvm.internal.o.f(j0Var, "getHalfScreenManger(...)");
            j0Var.f85933i = false;
            j0Var.m();
            j0Var.u((h7) currentPageView, null);
        }
    }
}
