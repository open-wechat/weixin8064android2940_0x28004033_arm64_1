package ge;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.platform.window.WxaWindowLayoutParams;
import com.tencent.mm.plugin.appbrand.rf;
import com.tencent.mm.plugin.appbrand.utils.m3;
import com.tencent.mm.plugin.appbrand.widget.q;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import h21.r;
import rd5.t0;
import ue.y;
import ue.z;

/* loaded from: classes8.dex */
public abstract class g implements p, nb1.p {
    private String _softOrientation;
    private final nb1.n activityOrientationHandler;
    private final DisplayMetrics displayMetrics;
    private final boolean dryRun;
    private int heightPx;
    private AppBrandInitConfigLU initConfig;
    private boolean isFold;
    private final boolean isFoldDevice;
    private boolean isLastInMultiWindowMode;
    private int lastLandscapeVHeight;
    private int lastLandscapeVWidth;
    private int lastOrientation;
    private int lastPortraitVHeight;
    private int lastPortraitVWidth;
    private int lastScreenHDp;
    private int lastScreenWDp;
    private int maxEdge;
    private int minEdge;
    private String orientation;
    private boolean resizable;

    /* renamed from: rt, reason: collision with root package name */
    private final AppBrandRuntime f237655rt;
    private float scale;
    private double systemRatio;
    private int widthPx;
    private b windowOrientation;

    public g(AppBrandRuntime rt5, nb1.n nVar, boolean z16) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        this.f237655rt = rt5;
        this.activityOrientationHandler = nVar;
        this.dryRun = z16;
        this.orientation = "portrait";
        this.scale = 1.0f;
        z zVar = y.f372556b;
        boolean z17 = false;
        boolean zE = zVar != null ? zVar.e() : false;
        this.isFoldDevice = zE;
        this.displayMetrics = new DisplayMetrics();
        if (zE && !rt5.k0().isInMultiWindowMode()) {
            z17 = true;
        }
        this.isFold = z17;
        this.systemRatio = -1.0d;
        Activity activityU = rt5.U();
        kotlin.jvm.internal.o.d(activityU);
        this.windowOrientation = parseOrientation(activityU.getResources().getConfiguration().orientation);
        Activity activityU2 = rt5.U();
        kotlin.jvm.internal.o.d(activityU2);
        this.lastOrientation = activityU2.getResources().getConfiguration().orientation;
        Activity activityU3 = rt5.U();
        kotlin.jvm.internal.o.d(activityU3);
        this.lastScreenWDp = activityU3.getResources().getConfiguration().screenWidthDp;
        Activity activityU4 = rt5.U();
        kotlin.jvm.internal.o.d(activityU4);
        this.lastScreenHDp = activityU4.getResources().getConfiguration().screenHeightDp;
        refreshDisplayInfo();
    }

    private final View getBackgroundView() {
        q qVar = this.f237655rt.f70478r;
        ViewParent parent = qVar != null ? qVar.getParent() : null;
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    private final b parseOrientation(int i16) {
        if (i16 == 1) {
            return b.f237644e;
        }
        if (i16 == 2) {
            return b.f237643d;
        }
        m2.s("Luggage.AppBrandWindowLayoutManager", "unexpected orientation [%d], fallback to portrait", Integer.valueOf(i16));
        return b.f237644e;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void refreshDisplayInfo() {
        /*
            r3 = this;
            android.graphics.Point r0 = new android.graphics.Point
            r0.<init>()
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r1 = r3.f237655rt
            android.app.Activity r1 = r1.U()
            kotlin.jvm.internal.o.d(r1)
            java.lang.String r2 = "window"
            java.lang.Object r1 = r1.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.o.e(r1, r2)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            android.view.Display r1 = r1.getDefaultDisplay()
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r2 = r3.f237655rt
            android.app.Activity r2 = r2.U()
            kotlin.jvm.internal.o.d(r2)
            boolean r2 = com.tencent.mm.plugin.appbrand.utils.m3.b(r2)
            if (r2 == 0) goto L44
            ue.z r2 = ue.y.f372556b
            if (r2 == 0) goto L38
            boolean r2 = r2.a()
            goto L39
        L38:
            r2 = 0
        L39:
            if (r2 == 0) goto L44
            r1.getRealSize(r0)
            android.util.DisplayMetrics r2 = r3.displayMetrics
            r1.getRealMetrics(r2)
            goto L4c
        L44:
            r1.getSize(r0)
            android.util.DisplayMetrics r2 = r3.displayMetrics
            r1.getMetrics(r2)
        L4c:
            int r1 = r0.x
            r3.widthPx = r1
            int r0 = r0.y
            r3.heightPx = r0
            int r0 = java.lang.Math.max(r1, r0)
            r3.maxEdge = r0
            int r0 = r3.widthPx
            int r1 = r3.heightPx
            int r0 = java.lang.Math.min(r0, r1)
            r3.minEdge = r0
            int r0 = r3.widthPx
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r3.heightPx
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "Luggage.AppBrandWindowLayoutManager"
            java.lang.String r2 = "refreshDisplayInfo: system [w,h] = [%d,%d]"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ge.g.refreshDisplayInfo():void");
    }

    private final void resetWindowOrientation() {
        if (!this.f237655rt.U || this.activityOrientationHandler == null) {
            return;
        }
        if (!TextUtils.isEmpty(this._softOrientation)) {
            m2.j("Luggage.AppBrandWindowLayoutManager", "resetWindowOrientation by softOrientation[%s]", this._softOrientation);
            this.activityOrientationHandler.b(nb1.m.c(this._softOrientation), null);
        } else {
            nb1.m mVarA = this.activityOrientationHandler.a();
            kotlin.jvm.internal.o.f(mVarA, "getCurrentOrientation(...)");
            m2.j("Luggage.AppBrandWindowLayoutManager", "resetWindowOrientation with orientation[%s]", mVarA);
            this.activityOrientationHandler.b(mVarA, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void set_softOrientation(java.lang.String r6) {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r0 = r5.f237655rt
            android.app.Activity r0 = r0.U()
            kotlin.jvm.internal.o.d(r0)
            java.lang.String r1 = "_softOrientation = [%s]"
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            java.lang.String r3 = "Luggage.AppBrandWindowLayoutManager"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            if (r6 == 0) goto L5f
            int r1 = r6.hashCode()
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r1 == r2) goto L45
            r2 = 729267099(0x2b77bb9b, float:8.8012383E-13)
            if (r1 == r2) goto L37
            r2 = 1430647483(0x5545f2bb, float:1.3602894E13)
            if (r1 == r2) goto L2a
            goto L5f
        L2a:
            java.lang.String r1 = "landscape"
            boolean r1 = r6.equals(r1)
            if (r1 == 0) goto L5f
            ge.b r1 = ge.b.f237643d
            r5.windowOrientation = r1
            goto L69
        L37:
            java.lang.String r1 = "portrait"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L40
            goto L5f
        L40:
            ge.b r1 = ge.b.f237644e
            r5.windowOrientation = r1
            goto L69
        L45:
            java.lang.String r1 = "auto"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L4e
            goto L5f
        L4e:
            android.content.res.Resources r1 = r0.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.orientation
            ge.b r1 = r5.parseOrientation(r1)
            r5.windowOrientation = r1
            goto L69
        L5f:
            java.lang.String r1 = "unhandled orientation = [%s]"
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            com.tencent.mm.sdk.platformtools.m2.s(r3, r1, r2)
        L69:
            r1 = 0
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r2 = r5.f237655rt     // Catch: nh5.b -> L7d
            com.tencent.mm.plugin.appbrand.page.g3 r2 = r2.d0()     // Catch: nh5.b -> L7d
            if (r2 == 0) goto L7d
            com.tencent.mm.plugin.appbrand.page.p5 r2 = r2.getPageView()     // Catch: nh5.b -> L7d
            if (r2 == 0) goto L7d
            nb1.k r2 = r2.Q0()     // Catch: nh5.b -> L7d
            goto L7e
        L7d:
            r2 = r1
        L7e:
            if (r2 == 0) goto L8b
            boolean r4 = r2 instanceof com.tencent.mm.plugin.appbrand.rf
            if (r4 == 0) goto L8b
            com.tencent.mm.plugin.appbrand.rf r2 = (com.tencent.mm.plugin.appbrand.rf) r2
            boolean r2 = r2.f83347p
            if (r2 == 0) goto L8b
            return
        L8b:
            r5._softOrientation = r6
            java.lang.String r6 = "set softOrientation"
            r2 = 1
            r5.tuningRtContentView(r6, r2)
            boolean r6 = r5.shouldInLargeScreenCompatMode()
            if (r6 != 0) goto L9d
            boolean r6 = r5.resizable
            if (r6 == 0) goto Lbd
        L9d:
            nb1.n r6 = r5.activityOrientationHandler
            if (r6 == 0) goto Lbd
            java.lang.String r6 = "_softOrientation: unlock orientation"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r6, r1)
            int r6 = r0.getRequestedOrientation()
            r0 = 14
            if (r6 == r0) goto Lbd
            r0 = -1
            if (r6 == r0) goto Lbd
            nb1.n r6 = r5.activityOrientationHandler
            nb1.m r0 = nb1.m.UNSPECIFIED
            ge.c r1 = new ge.c
            r1.<init>(r5)
            r6.b(r0, r1)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ge.g.set_softOrientation(java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tuningRtContentView(String str, boolean z16) {
        tuningRtContentView(true, false, str, z16);
    }

    public static /* synthetic */ void tuningRtContentView$default(g gVar, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tuningRtContentView");
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        gVar.tuningRtContentView(str, z16);
    }

    @Override // nb1.p
    public nb1.k createFullscreenHandler(nb1.i iVar) {
        Activity activityU = this.f237655rt.U();
        if (activityU == null) {
            activityU = null;
        }
        nb1.g gVarK0 = this.f237655rt.k0();
        kotlin.jvm.internal.o.f(gVarK0, "getWindowAndroid(...)");
        return new rf(gVarK0, iVar, activityU);
    }

    @Override // nb1.p
    public boolean forceLightMode() {
        return false;
    }

    public int getBackgroundColor() {
        return R.color.f35333d;
    }

    public final AppBrandInitConfigLU getInitConfig() {
        return this.initConfig;
    }

    public final int getLastLandscapeVHeight() {
        return this.lastLandscapeVHeight;
    }

    public final int getLastLandscapeVWidth() {
        return this.lastLandscapeVWidth;
    }

    public final int getLastPortraitVHeight() {
        return this.lastPortraitVHeight;
    }

    public final int getLastPortraitVWidth() {
        return this.lastPortraitVWidth;
    }

    @Override // nb1.p
    public nb1.n getOrientationHandler() {
        nb1.g gVarK0 = this.f237655rt.k0();
        kotlin.jvm.internal.o.f(gVarK0, "getWindowAndroid(...)");
        return new pb1.b(gVarK0);
    }

    public final boolean getResizable() {
        return this.resizable;
    }

    public final AppBrandRuntime getRt() {
        return this.f237655rt;
    }

    @Override // nb1.p
    public float getScale() {
        return this.scale;
    }

    public abstract /* synthetic */ nb1.f getStatusBar();

    @Override // nb1.p
    public DisplayMetrics getVDisplayMetrics() {
        return getVDisplayMetrics(false);
    }

    @Override // ge.p
    public void init(AppBrandInitConfigLU initConfig) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        this.initConfig = initConfig;
        this.resizable = initConfig.N.f73042z;
        tuningRtContentView$default(this, true, false, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, false, 8, null);
    }

    public final boolean isFold() {
        return this.isFold;
    }

    @Override // nb1.p
    public boolean isLargeScreenWindow() {
        Activity activityU = this.f237655rt.U();
        kotlin.jvm.internal.o.d(activityU);
        return m3.b(activityU) && !shouldInLargeScreenCompatMode();
    }

    @Override // ge.p
    public void onAppConfigGot(r appConfig) {
        kotlin.jvm.internal.o.g(appConfig, "appConfig");
        String str = "portrait";
        this.orientation = "portrait";
        String str2 = appConfig.a().f258328m;
        if (str2 == null) {
            String str3 = appConfig.f258356r.f258127a;
            if (str3 != null) {
                if (!(str3.length() == 0)) {
                    str = str3;
                }
            }
            this.orientation = str;
        } else {
            this.orientation = str2;
        }
        boolean z16 = appConfig.f258362x;
        boolean z17 = this.resizable;
        if (z17 != z16) {
            this.resizable = z16;
            tuningRtContentView$default(this, "redundancy field check fail", false, 2, null);
            m2.s("Luggage.AppBrandWindowLayoutManager", "setResizableToWindow: redundancy field check fail, please call complexzeng to fix, fromAttr = [%b], fromAppJson = [%b]", Boolean.valueOf(z17), Boolean.valueOf(z16));
        }
    }

    @Override // ge.p
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        if (this.lastOrientation != newConfig.orientation && kotlin.jvm.internal.o.b(this._softOrientation, "auto") && shouldInLargeScreenCompatMode() && !this.resizable) {
            this.windowOrientation = parseOrientation(newConfig.orientation);
        }
        int i16 = this.lastOrientation;
        int i17 = newConfig.orientation;
        if (i16 != i17 || newConfig.screenHeightDp != this.lastScreenHDp || newConfig.screenWidthDp != this.lastScreenWDp) {
            this.isFold = this.isFoldDevice || (!(newConfig.screenHeightDp == this.lastScreenHDp && newConfig.screenWidthDp == this.lastScreenWDp) && i16 == i17);
            if (this.f237655rt.k0().isInMultiWindowMode() || this.isLastInMultiWindowMode) {
                this.isFold = false;
            }
            this.isLastInMultiWindowMode = this.f237655rt.k0().isInMultiWindowMode();
            refreshDisplayInfo();
            if (this.isFold && (newConfig.screenHeightDp != this.lastScreenHDp || newConfig.screenWidthDp != this.lastScreenWDp)) {
                resetWindowOrientation();
            }
            View backgroundView = getBackgroundView();
            if (backgroundView != null) {
                backgroundView.addOnLayoutChangeListener(new d(backgroundView, this));
            }
        }
        this.lastOrientation = newConfig.orientation;
        this.lastScreenHDp = newConfig.screenHeightDp;
        this.lastScreenWDp = newConfig.screenWidthDp;
    }

    @Override // ge.p
    public void onInitConfigUpdated(AppBrandInitConfigLU initConfig) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        this.initConfig = initConfig;
        this.resizable = initConfig.N.f73042z;
        if (shouldInLargeScreenCompatMode()) {
            Activity activityU = this.f237655rt.U();
            kotlin.jvm.internal.o.d(activityU);
            Configuration configuration = activityU.getResources().getConfiguration();
            kotlin.jvm.internal.o.f(configuration, "getConfiguration(...)");
            onConfigurationChanged(configuration);
        }
        tuningRtContentView$default(this, true, true, "onInitConfigUpdated", false, 8, null);
    }

    public final void setInitConfig(AppBrandInitConfigLU appBrandInitConfigLU) {
        this.initConfig = appBrandInitConfigLU;
    }

    public final void setLastLandscapeVHeight(int i16) {
        this.lastLandscapeVHeight = i16;
    }

    public final void setLastLandscapeVWidth(int i16) {
        this.lastLandscapeVWidth = i16;
    }

    public final void setLastPortraitVHeight(int i16) {
        this.lastPortraitVHeight = i16;
    }

    public final void setLastPortraitVWidth(int i16) {
        this.lastPortraitVWidth = i16;
    }

    public final void setResizable(boolean z16) {
        this.resizable = z16;
    }

    @Override // nb1.p
    public void setSoftOrientation(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        set_softOrientation(name);
    }

    public boolean shouldInLargeScreenCompatMode() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return m3.b(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.util.DisplayMetrics getVDisplayMetrics(boolean r15) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ge.g.getVDisplayMetrics(boolean):android.util.DisplayMetrics");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tuningRtContentView(boolean z16, boolean z17, String str, boolean z18) {
        if (!kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper())) {
            ((t0) t0.f344539d).B(new e(this, z16, z17, str, z18));
            return;
        }
        View backgroundView = getBackgroundView();
        if (!shouldInLargeScreenCompatMode() || backgroundView == null) {
            return;
        }
        DisplayMetrics vDisplayMetrics = getVDisplayMetrics(z18);
        m2.j("Luggage.AppBrandWindowLayoutManager", "tuningRtContentView[%s %s]: orientation = [%s], vdmW = [%d], vdmH = [%d]", str, this.f237655rt.f70470m, this.windowOrientation, Integer.valueOf(vDisplayMetrics.widthPixels), Integer.valueOf(vDisplayMetrics.heightPixels));
        this.f237655rt.f70475p1 = true;
        if ((!backgroundView.isLaidOut() && z16) || z17) {
            backgroundView.post(new f(this));
            return;
        }
        int measuredWidth = backgroundView.getMeasuredWidth();
        int measuredHeight = backgroundView.getMeasuredHeight();
        m2.j("Luggage.AppBrandWindowLayoutManager", "tuningRtContentView[%s %s]: width [%d], height[%d]", str, this.f237655rt.f70470m, Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight));
        float f16 = (measuredWidth * 1.0f) / vDisplayMetrics.widthPixels;
        float f17 = (measuredHeight * 1.0f) / vDisplayMetrics.heightPixels;
        float fMin = Math.min(f16, f17);
        m2.j("Luggage.AppBrandWindowLayoutManager", "tuningRtContentView[%s %s]: scaleMin = [%f], scaleMax = [%f]", str, this.f237655rt.f70470m, Float.valueOf(fMin), Float.valueOf(Math.max(f16, f17)));
        this.scale = fMin;
        WxaWindowLayoutParams wxaWindowLayoutParams = new WxaWindowLayoutParams(vDisplayMetrics.widthPixels, vDisplayMetrics.heightPixels);
        ((FrameLayout.LayoutParams) wxaWindowLayoutParams).gravity = 17;
        wxaWindowLayoutParams.f82474a = this.scale;
        if (this.dryRun) {
            return;
        }
        this.f237655rt.k0().G1(wxaWindowLayoutParams, this.f237655rt);
        nb1.g gVarK0 = this.f237655rt.k0();
        Activity activityU = this.f237655rt.U();
        kotlin.jvm.internal.o.d(activityU);
        int backgroundColor = getBackgroundColor();
        Object obj = u3.j.f369215a;
        gVarK0.q6(u3.f.a(activityU, backgroundColor), this.f237655rt);
        AppBrandRuntime appBrandRuntime = this.f237655rt;
        q qVar = appBrandRuntime.f70478r;
        Activity activityU2 = appBrandRuntime.U();
        kotlin.jvm.internal.o.d(activityU2);
        qVar.setBackgroundColor(u3.f.a(activityU2, getBackgroundColor()));
    }

    public static /* synthetic */ void tuningRtContentView$default(g gVar, boolean z16, boolean z17, String str, boolean z18, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tuningRtContentView");
        }
        if ((i16 & 8) != 0) {
            z18 = false;
        }
        gVar.tuningRtContentView(z16, z17, str, z18);
    }

    public /* synthetic */ g(AppBrandRuntime appBrandRuntime, nb1.n nVar, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(appBrandRuntime, nVar, (i16 & 4) != 0 ? false : z16);
    }
}
