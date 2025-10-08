package com.tencent.liteapp.ui;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterShellArgs;
import io.flutter.plugin.platform.PlatformPlugin;
import io.flutter.view.FlutterMain;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public class WxaLiteAppBaseView extends FrameLayout implements uf5.l, androidx.lifecycle.x, androidx.lifecycle.y, sf5.b, LiteAppCenter.ILiteAppUICallback, a {
    public static final /* synthetic */ int V = 0;
    public boolean A;
    public int B;
    public boolean C;
    public LiteAppReferrerInfo D;
    public final boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public LiteAppCenter.PageConfig f27562J;
    public tc.j K;
    public boolean L;
    public float M;
    public float N;
    public float P;
    public boolean Q;
    public boolean R;
    public WxaLiteAppStartReport S;
    public tc.h T;
    public final tc.g U;

    /* renamed from: d */
    public LiteAppReporter f27563d;

    /* renamed from: e */
    public String f27564e;

    /* renamed from: f */
    public uf5.a f27565f;

    /* renamed from: g */
    public View f27566g;

    /* renamed from: h */
    public int f27567h;

    /* renamed from: i */
    public final LiteAppCenter.LVUICallback f27568i;

    /* renamed from: m */
    public long f27569m;

    /* renamed from: n */
    public long f27570n;

    /* renamed from: o */
    public LiteAppCenter.PageInfo f27571o;

    /* renamed from: p */
    public long f27572p;

    /* renamed from: q */
    public boolean f27573q;

    /* renamed from: r */
    public String f27574r;

    /* renamed from: s */
    public String f27575s;

    /* renamed from: t */
    public String f27576t;

    /* renamed from: u */
    public String f27577u;

    /* renamed from: v */
    public String f27578v;

    /* renamed from: w */
    public long f27579w;

    /* renamed from: x */
    public boolean f27580x;

    /* renamed from: y */
    public boolean f27581y;

    /* renamed from: z */
    public boolean f27582z;

    static {
        FlutterActivityLaunchConfigs.BackgroundMode.opaque.name();
    }

    public WxaLiteAppBaseView(Context context) {
        super(context);
        this.f27563d = null;
        this.f27567h = 0;
        this.f27570n = -1L;
        this.f27572p = -1L;
        this.f27573q = false;
        this.f27575s = "";
        this.f27576t = "";
        this.f27579w = 0L;
        this.f27580x = false;
        this.f27581y = false;
        this.f27582z = false;
        this.A = true;
        this.B = 0;
        this.C = false;
        this.D = null;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.L = false;
        this.M = 1.0f;
        this.N = 0.0f;
        this.P = 0.0f;
        this.Q = false;
        this.R = false;
        this.U = new l(this);
        this.f27568i = new LiteAppCenter.LVUICallback(this.f27574r, this);
        this.E = getLifecycleOwner() != null;
    }

    private void d(WxaLiteAppStartReport wxaLiteAppStartReport) {
        if (this.R) {
            return;
        }
        this.R = true;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            WxaLiteAppStartReport.a(liteAppReporter, wxaLiteAppStartReport);
        }
        try {
            String strB = wxaLiteAppStartReport.b();
            rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "reportStartLiteApp %s", strB);
            LiteAppCenter.IWxaLiteAppCallback iWxaLiteAppCallback = LiteAppCenter.mCallback;
            if (iWxaLiteAppCallback != null) {
                iWxaLiteAppCallback.dataReporting("startLiteAppTimeLine", strB, wxaLiteAppStartReport.f27524d);
            }
        } catch (Exception e16) {
            rc.c.b("WxaLiteApp.WxaLiteAppBaseView", e16.toString(), new Object[0]);
        }
    }

    public void a() {
        tc.g gVar;
        if (this.f27573q) {
            onPause();
            onStop();
        }
        this.Q = true;
        this.f27565f.g(true);
        androidx.lifecycle.y lifecycleOwner = getLifecycleOwner();
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().c(this);
        }
        LiteAppCenter.unsetUICallback(this.f27569m, this.f27568i);
        LiteAppCenter.unsetReporter(this.f27569m);
        sc.d.f354658b.a().c(this.f27574r);
        tc.h hVar = this.T;
        if (hVar == null || (gVar = this.U) == null) {
            return;
        }
        hVar.f363429f.remove(gVar);
    }

    @Override // uf5.l
    public boolean a0(Runnable runnable) {
        if (this.B == 0) {
            return false;
        }
        return LiteAppCenter.keepAlive(this.f27574r + "_" + this.f27575s + "_" + this.f27576t, this.f27567h, this.f27569m, this.B, runnable, 0);
    }

    public void b() {
        if (this.f27565f == null) {
            return;
        }
        this.G = false;
        onPause();
        onStop();
        onDestroy();
    }

    public void c() {
        addView(this.f27566g, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void callDynamicModule(Method method, ic.c cVar, Object[] objArr) {
        new Handler(Looper.getMainLooper()).post(new q(this, method, cVar, objArr));
    }

    @Override // io.flutter.embedding.android.FlutterEngineConfigurator
    public void cleanUpFlutterEngine(FlutterEngine flutterEngine) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
    }

    @Override // io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
    }

    public void e() {
        if (this.f27579w <= 0) {
            return;
        }
        Point pointC = yq.u.c(getContext());
        Context context = gc.c.f237189b;
        if (context == null) {
            kotlin.jvm.internal.o.o("appContext");
            throw null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int flutterViewWidth = getFlutterViewWidth();
        int flutterViewHeight = getFlutterViewHeight();
        float f16 = displayMetrics.density;
        float f17 = 48 * f16;
        long j16 = this.f27569m;
        float f18 = this.N;
        if (f18 <= 0.0f) {
            f18 = flutterViewWidth / f16;
        }
        float f19 = this.P;
        if (f19 <= 0.0f) {
            f19 = flutterViewHeight / f16;
        }
        LiteAppCenter.setDisplayParams(j16, f18, f19, pointC.x / f16, pointC.y / f16, displayMetrics.densityDpi, f16, f17 / f16, 0.0f, 0.0f);
        this.P = 0.0f;
        this.N = 0.0f;
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "updateLvCppDisplayParams SetDisplayParams appPtr=%d, w=%d h=%d screen=%d,%d densityDpi=%d density=%f", Long.valueOf(this.f27579w), Integer.valueOf(flutterViewWidth), Integer.valueOf(flutterViewHeight), Integer.valueOf(pointC.x), Integer.valueOf(pointC.y), Integer.valueOf(displayMetrics.densityDpi), Float.valueOf(displayMetrics.density));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x007e  */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.os.Bundle, android.view.LayoutInflater, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() {
        /*
            Method dump skipped, instructions count: 863
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteapp.ui.WxaLiteAppBaseView.f():void");
    }

    public void g() {
        b();
    }

    public String getActivityId() {
        if (TextUtils.isEmpty(this.f27564e)) {
            this.f27564e = String.format("%d-%d", Long.valueOf(System.currentTimeMillis()), Integer.valueOf(hashCode()));
        }
        return this.f27564e;
    }

    @Override // uf5.l
    public String getAppBundlePath() {
        return FlutterMain.findAppBundlePath();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getAppUuid() {
        return this.f27569m;
    }

    public FlutterActivityLaunchConfigs.BackgroundMode getBackgroundMode() {
        return FlutterActivityLaunchConfigs.BackgroundMode.transparent;
    }

    @Override // uf5.l
    public String getCachedEngineId() {
        return null;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Context getCurrentContext() {
        return super.getContext();
    }

    @Override // uf5.l
    public String getDartEntrypointFunctionName() {
        return FlattProperty.PROC_MM;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getDataUuid() {
        return -1L;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Bundle getExtraData() {
        Activity activity = getActivity();
        if (activity != null && activity.getIntent().hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
            return activity.getIntent().getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
        }
        return null;
    }

    @Override // uf5.l
    public sf5.b getFlutterActivity() {
        return this;
    }

    @Override // sf5.b
    /* renamed from: getFlutterEngineId */
    public int getF27495f() {
        return this.f27567h;
    }

    public FlutterShellArgs getFlutterShellArgs() {
        Activity activity = getActivity();
        if (activity == null) {
            return null;
        }
        return FlutterShellArgs.fromIntent(activity.getIntent());
    }

    public int getFlutterViewHeight() {
        return getMeasuredHeight();
    }

    @Override // sf5.b
    public String getFlutterViewId() {
        rc.c.a("WxaLiteApp.WxaLiteAppBaseView", "getFlutterViewId %s", Long.valueOf(this.f27570n));
        return String.valueOf(this.f27570n);
    }

    @Override // sf5.b
    public String getFlutterViewName() {
        return String.valueOf(this.f27572p);
    }

    @Override // sf5.b
    /* renamed from: getFlutterViewParams */
    public Map getD() {
        if (this.f27571o == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("activityId", Long.valueOf(this.f27571o.appUuid));
        map.put("appId", this.f27574r);
        map.put("appPtr", Long.valueOf(this.f27571o.appPtr));
        map.put("pageViewId", Long.valueOf(this.f27571o.pageId));
        map.put("basePath", this.f27571o.basePath);
        map.put("pageRenderPtr", Long.valueOf(this.f27571o.renderId));
        map.put("flags", Integer.valueOf(this.f27571o.flags));
        map.put("startTime", Long.valueOf(System.currentTimeMillis()));
        return map;
    }

    public int getFlutterViewWidth() {
        return getMeasuredWidth();
    }

    @Override // uf5.l
    public String getInitialRoute() {
        return "/";
    }

    @Override // uf5.l, androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return new androidx.lifecycle.b0(this);
    }

    public androidx.lifecycle.y getLifecycleOwner() {
        boolean z16;
        Object context = getContext();
        while (true) {
            z16 = context instanceof androidx.lifecycle.y;
            if (z16 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (z16) {
            return (androidx.lifecycle.y) context;
        }
        return null;
    }

    @Override // uf5.l
    public RenderMode getRenderMode() {
        return getBackgroundMode() == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? RenderMode.surface : RenderMode.texture;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public LiteAppCenter.SystemInfo getSystemInfo() {
        LiteAppCenter.SystemInfo systemInfo = LiteAppCenter.mCallback.getSystemInfo();
        systemInfo.appId = this.f27574r;
        systemInfo.isHalfScreen = false;
        return systemInfo;
    }

    @Override // uf5.l
    public TransparencyMode getTransparencyMode() {
        return getBackgroundMode() == FlutterActivityLaunchConfigs.BackgroundMode.opaque ? TransparencyMode.opaque : TransparencyMode.transparent;
    }

    @Override // com.tencent.liteapp.ui.a
    /* renamed from: getWxaLiteAppActivity */
    public Activity getF27503q() {
        return getActivity();
    }

    @Override // com.tencent.liteapp.ui.a
    public void h1(Map map) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public boolean hasCutOut() {
        return false;
    }

    @Override // com.tencent.liteapp.ui.a
    public void hideKeyboard() {
    }

    @Override // com.tencent.liteapp.ui.a
    public void i() {
    }

    @Override // com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(boolean z16) {
        new Handler(Looper.getMainLooper()).post(new n(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.E && this.F) {
            onStart();
            onResume();
        }
        this.F = true;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onBodySizeChange(String str, long j16, long j17, float f16, float f17) {
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "onBodySizeChange appId=%s appUuid=%d, pageId=%d width=%f height=%f", str, Long.valueOf(j16), Long.valueOf(j17), Float.valueOf(f16), Float.valueOf(f17));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rc.c.b("WxaLiteApp.WxaLiteAppBaseView", "Check Sum Fail, appId: %s, path: %s", str, (String) it.next());
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rc.c.b("WxaLiteApp.WxaLiteAppBaseView", "Check BaseLib Sum Fail, appId: %s, path: %s", str, (String) it.next());
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zIsCurrentDarkMode = LiteAppCenter.isCurrentDarkMode();
        if (zIsCurrentDarkMode != this.L) {
            rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "DarkMode change %b", Boolean.valueOf(zIsCurrentDarkMode));
            this.L = zIsCurrentDarkMode;
            LiteAppCenter.updateDarkMode(zIsCurrentDarkMode);
        }
        float f16 = configuration.fontScale;
        if (f16 == this.M || !LiteAppCenter.fontScaleFollowSystem) {
            return;
        }
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "fontScale change %b", Float.valueOf(f16));
        float f17 = configuration.fontScale;
        this.M = f17;
        LiteAppCenter.updateFontScale(f17);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCreateLitePageViewFinish(LiteAppCenter.PageInfo pageInfo) {
        this.f27571o = pageInfo;
        WxaLiteAppStartReport wxaLiteAppStartReport = this.S;
        if (wxaLiteAppStartReport != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            WxaLiteAppStartReport wxaLiteAppStartReport2 = this.S;
            wxaLiteAppStartReport.E = jCurrentTimeMillis - wxaLiteAppStartReport2.D;
            wxaLiteAppStartReport2.C = pageInfo.success;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            WxaLiteAppStartReport wxaLiteAppStartReport3 = this.S;
            wxaLiteAppStartReport2.F = jCurrentTimeMillis2 - wxaLiteAppStartReport3.f27529i;
            wxaLiteAppStartReport3.f27543z = pageInfo.isPreload;
            if (wxaLiteAppStartReport3.G != 0) {
                d(wxaLiteAppStartReport3);
            }
        }
        Map d16 = getD();
        if (d16 != null) {
            if (d16.containsKey("appId")) {
                String strValueOf = String.valueOf(d16.get("appId"));
                this.f27574r = strValueOf;
                this.f27568i.appId = strValueOf;
            }
            if (d16.containsKey("appPtr")) {
                this.f27579w = Long.valueOf(d16.get("appPtr").toString()).longValue();
            }
            if (d16.containsKey("pageViewId")) {
                this.f27572p = Long.valueOf(d16.get("pageViewId").toString()).longValue();
            }
            if (d16.containsKey("activityId")) {
                this.f27564e = d16.get("activityId").toString();
            }
            if (d16.containsKey("pageRenderPtr")) {
                Long.valueOf(d16.get("pageRenderPtr").toString()).longValue();
            }
        }
        LiteAppCenter.setAutoSize(this.f27569m, this.f27581y, this.f27582z, false);
        e();
        getViewTreeObserver().addOnGlobalLayoutListener(new r(this, new WeakReference(this)));
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    public void onDestroy() {
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "onDestroy", new Object[0]);
        if (this.Q || this.f27573q) {
            return;
        }
        a();
    }

    @Override // uf5.l
    public void onFlutterUiDisplayed() {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onLayoutComplete(String str, long j16, long j17, float f16, float f17) {
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "onLayoutComplete appId=%s appUuid=%d, pageId=%d width=%f height=%f", str, Long.valueOf(j16), Long.valueOf(j17), Float.valueOf(f16), Float.valueOf(f17));
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
    public void onPause() {
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "onPause", new Object[0]);
        if (this.Q || this.f27565f == null || this.H) {
            return;
        }
        tc.j jVar = this.K;
        if (jVar != null) {
            jVar.f363435e.disable();
            jVar.f363434d = null;
            this.K = null;
        }
        LiteAppCenter.unRegisterAudioBroadCaseReceiver(getContext());
        this.f27565f.i();
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public void onResume() {
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "onResume", new Object[0]);
        if (this.f27565f == null || this.H) {
            return;
        }
        if (this.K == null) {
            this.K = new tc.j(getCurrentContext(), 2);
        }
        LiteAppCenter.registerAudioBroadCaseReceiver(getContext());
        this.f27565f.l();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onShowPageTimeStamp(long j16, LiteAppCenter.PageShowInfo pageShowInfo) {
        WxaLiteAppStartReport wxaLiteAppStartReport = this.S;
        if (wxaLiteAppStartReport != null) {
            wxaLiteAppStartReport.H = pageShowInfo;
            long jCurrentTimeMillis = System.currentTimeMillis();
            WxaLiteAppStartReport wxaLiteAppStartReport2 = this.S;
            wxaLiteAppStartReport.G = jCurrentTimeMillis - wxaLiteAppStartReport2.f27529i;
            if (wxaLiteAppStartReport2.F != 0) {
                d(wxaLiteAppStartReport2);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        Context context = gc.c.f237189b;
        if (context == null) {
            kotlin.jvm.internal.o.o("appContext");
            throw null;
        }
        Float fValueOf = Float.valueOf(context.getResources().getDisplayMetrics().density);
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "updateLvCppDisplayParams updateSize appPtr=%d, w=%d,%d old=%d,%d density=%f", Long.valueOf(this.f27579w), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), fValueOf);
        float fFloatValue = i16 / fValueOf.floatValue();
        float fFloatValue2 = i17 / fValueOf.floatValue();
        if (this.f27579w > 0) {
            LiteAppCenter.updateSize(this.f27569m, fFloatValue, fFloatValue2);
        } else {
            this.P = fFloatValue2;
            this.N = fFloatValue;
        }
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_START)
    public void onStart() {
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "onStart", new Object[0]);
        if (this.G) {
            return;
        }
        this.G = true;
        this.f27565f.m();
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
    public void onStop() {
        rc.c.c("WxaLiteApp.WxaLiteAppBaseView", "onStop", new Object[0]);
        if (this.Q) {
            return;
        }
        this.f27565f.n();
    }

    @Override // uf5.l
    public PlatformPlugin providePlatformPlugin(Activity activity, FlutterEngine flutterEngine) {
        if (activity == null || flutterEngine == null) {
            return null;
        }
        return new PlatformPlugin(activity, flutterEngine.getPlatformChannel());
    }

    @Override // com.tencent.liteapp.ui.a
    public void r6() {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void releaseKeepAlive() {
        this.B = 0;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setCanOverScroll(boolean z16) {
        this.A = z16;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setFlags(int i16) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setForbidRightGestureEnable(boolean z16) {
        super.setForbidRightGestureEnable(z16);
        HashMap map = new HashMap();
        map.put("activityId", String.valueOf(this.f27564e));
        map.put("enable", Boolean.valueOf(z16));
        new Handler(Looper.getMainLooper()).post(new m(this, map));
        this.I = z16;
    }

    @Override // com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
    }

    @Override // android.view.View, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setKeepScreenOn(boolean z16) {
        new Handler(Looper.getMainLooper()).post(new o(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setPageOrientation(int i16) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setScreenshotEnabled(boolean z16) {
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new p(this, z16, activity));
    }

    public void setStore(com.tencent.mm.plugin.lite.s sVar) {
        this.f27568i.setStore(sVar);
    }

    @Override // uf5.l
    public boolean shouldAttachEngineToActivity() {
        return getActivity() != null;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void showPage(LiteAppCenter.PageInfo pageInfo) {
        this.f27571o = pageInfo;
        this.f27572p = pageInfo.pageId;
        if (this.f27574r.equals(pageInfo.appId)) {
            return;
        }
        e();
    }

    @Override // com.tencent.liteapp.ui.a
    public void v() {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateLong(long j16) {
        Vibrator vibrator;
        Activity activity = getActivity();
        if (activity == null || (vibrator = (Vibrator) activity.getSystemService("vibrator")) == null) {
            return;
        }
        vibrator.vibrate(j16);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateShort(long j16, int i16) {
        Vibrator vibrator;
        Activity activity = getActivity();
        if (activity == null || (vibrator = (Vibrator) activity.getSystemService("vibrator")) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26 || !vibrator.hasAmplitudeControl()) {
            vibrator.vibrate(j16);
        } else {
            vibrator.vibrate(VibrationEffect.createOneShot(j16, i16));
        }
    }

    @Override // sf5.b
    public Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
