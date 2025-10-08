package com.tencent.liteapp;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.liteapp.ui.a;
import com.tencent.liteapp.ui.f;
import com.tencent.liteapp.ui.g;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.logic.z0;
import com.tencent.mm.plugin.lite.p;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetSetForbidRightGestureEnableMessage;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetUpdatePopGestureEnableMessage;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gc.e;
import gc.h;
import gc.k;
import gc.l;
import gc.q;
import gc.r;
import gc.s;
import gc.t;
import gc.w;
import gc.x;
import i40.g0;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import io.flutter.plugin.common.BinaryMessenger;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import qf5.n;
import rc.c;
import sc.d;
import sf5.b;
import tc.j;
import yq.u;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u008b\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\b \u0010!\u00a8\u0006\""}, d2 = {"Lcom/tencent/liteapp/WxaLiteAppWidgetAdapter;", "Lsf5/b;", "Lcom/tencent/liteapp/ui/a;", "Lcom/tencent/mm/plugin/lite/LiteAppCenter$ILiteAppUICallback;", "Lcom/tencent/liteapp/ui/g;", "Landroidx/lifecycle/v;", "", "appUuid", "engineId", "pluginHash", "", "appId", WxaLiteAppInfo.KEY_PAGE, "query", ConstantsKinda.INTENT_LITEAPP_PATH, "signatureKey", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetFlutterPluginApi;", "pluginApi", "Landroid/content/Context;", "applicationContext", "Lio/flutter/embedding/engine/FlutterEngine;", "flutterEngine", "Landroid/app/Activity;", "flutterActivity", "", "flutterLifecycle", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Lcom/tencent/liteapp/report/WxaLiteAppStartReport;", "startReport", "Lio/flutter/embedding/engine/plugins/PluginRegistry;", "pluginRegistry", "<init>", "(IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetFlutterPluginApi;Landroid/content/Context;Lio/flutter/embedding/engine/FlutterEngine;Landroid/app/Activity;Ljava/lang/Object;Lio/flutter/plugin/common/BinaryMessenger;Lcom/tencent/liteapp/report/WxaLiteAppStartReport;Lio/flutter/embedding/engine/plugins/PluginRegistry;)V", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class WxaLiteAppWidgetAdapter implements b, a, LiteAppCenter.ILiteAppUICallback, g, v {
    public float A;
    public LiteAppCenter.PageInfo B;
    public boolean C;
    public final Map D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f27492J;
    public int K;
    public int L;
    public j M;
    public ImageView N;

    /* renamed from: d, reason: collision with root package name */
    public final int f27493d;

    /* renamed from: e, reason: collision with root package name */
    public final int f27494e;

    /* renamed from: f, reason: collision with root package name */
    public final int f27495f;

    /* renamed from: g, reason: collision with root package name */
    public final String f27496g;

    /* renamed from: h, reason: collision with root package name */
    public final String f27497h;

    /* renamed from: i, reason: collision with root package name */
    public String f27498i;

    /* renamed from: m, reason: collision with root package name */
    public final String f27499m;

    /* renamed from: n, reason: collision with root package name */
    public final String f27500n;

    /* renamed from: o, reason: collision with root package name */
    public final WxaLiteAppWidgetFlutterPluginApi f27501o;

    /* renamed from: p, reason: collision with root package name */
    public final Context f27502p;

    /* renamed from: q, reason: collision with root package name */
    public final Activity f27503q;

    /* renamed from: r, reason: collision with root package name */
    public final Object f27504r;

    /* renamed from: s, reason: collision with root package name */
    public final BinaryMessenger f27505s;

    /* renamed from: t, reason: collision with root package name */
    public final WxaLiteAppStartReport f27506t;

    /* renamed from: u, reason: collision with root package name */
    public final PluginRegistry f27507u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.liteapp.ui.j f27508v;

    /* renamed from: w, reason: collision with root package name */
    public LiteAppCenter.PageConfig f27509w;

    /* renamed from: x, reason: collision with root package name */
    public LiteAppCenter.LVUICallback f27510x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f27511y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f27512z;

    public WxaLiteAppWidgetAdapter(int i16, int i17, int i18, String appId, String page, String query, String path, String signatureKey, WxaLiteAppWidgetFlutterPluginApi pluginApi, Context applicationContext, FlutterEngine flutterEngine, Activity flutterActivity, Object flutterLifecycle, BinaryMessenger binaryMessenger, WxaLiteAppStartReport startReport, PluginRegistry pluginRegistry) {
        o.g(appId, "appId");
        o.g(page, "page");
        o.g(query, "query");
        o.g(path, "path");
        o.g(signatureKey, "signatureKey");
        o.g(pluginApi, "pluginApi");
        o.g(applicationContext, "applicationContext");
        o.g(flutterEngine, "flutterEngine");
        o.g(flutterActivity, "flutterActivity");
        o.g(flutterLifecycle, "flutterLifecycle");
        o.g(binaryMessenger, "binaryMessenger");
        o.g(startReport, "startReport");
        o.g(pluginRegistry, "pluginRegistry");
        this.f27493d = i16;
        this.f27494e = i17;
        this.f27495f = i18;
        this.f27496g = appId;
        this.f27497h = page;
        this.f27498i = query;
        this.f27499m = path;
        this.f27500n = signatureKey;
        this.f27501o = pluginApi;
        this.f27502p = applicationContext;
        this.f27503q = flutterActivity;
        this.f27504r = flutterLifecycle;
        this.f27505s = binaryMessenger;
        this.f27506t = startReport;
        this.f27507u = pluginRegistry;
        startReport.f27524d = appId;
        startReport.f27529i = System.currentTimeMillis();
        startReport.f27526f = page;
        startReport.f27525e = this.f27498i;
        this.A = 1.0f;
        this.D = new LinkedHashMap();
        this.E = -1;
        this.F = -1;
        this.G = -1;
    }

    @Override // com.tencent.liteapp.ui.a
    public void V0() {
        ImageView imageView;
        LiteAppCenter.PageConfig pageConfig = this.f27509w;
        o.d(pageConfig);
        if (pageConfig.backgroundImage == null || (imageView = this.N) == null) {
            return;
        }
        o.d(imageView);
        ViewParent parent = imageView.getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(this.N);
        c.c("LiteApp.WxaLiteAppWidgetAdapter", "remove backgroundImage " + this.N, new Object[0]);
        this.N = null;
    }

    public final void a() {
        n nVarI = n.i();
        nVarI.f336585f.remove(getFlutterViewId());
        b bVar = nVarI.f336584e;
        if (bVar != null && bVar == this) {
            nVarI.f336584e = null;
        }
        x xVarC = c();
        String appId = this.f27496g;
        if (xVarC != null) {
            o.g(appId, "appId");
            ((MMFlutterViewActivity) xVarC).f129123u = null;
        }
        j jVar = this.M;
        if (jVar != null) {
            jVar.f363435e.disable();
            jVar.f363434d = null;
            this.M = null;
        }
        LiteAppCenter.unRegisterAudioBroadCaseReceiver(this.f27503q);
        Object obj = this.f27504r;
        if (obj instanceof HiddenLifecycleReference) {
            ((HiddenLifecycleReference) obj).getLifecycle().c(this);
        }
        long j16 = this.f27493d;
        LiteAppCenter.unsetUICallback(j16, this.f27510x);
        LiteAppCenter.unsetReporter(j16);
        d.f354658b.a().c(appId);
    }

    public final Size b() {
        Activity activity = this.f27503q;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        if (windowManager != null) {
            if (Build.VERSION.SDK_INT < 30) {
                Point point = new Point();
                windowManager.getDefaultDisplay().getRealSize(point);
                new Size(point.x, point.y);
                return (point.x == 0 || point.y == 0) ? new Size(activity.getResources().getDisplayMetrics().widthPixels, activity.getResources().getDisplayMetrics().heightPixels) : new Size(point.x, point.y);
            }
            int iWidth = windowManager.getCurrentWindowMetrics().getBounds().width();
            int iHeight = windowManager.getCurrentWindowMetrics().getBounds().height();
            if (iWidth != 0 && iHeight != 0) {
                return new Size(iWidth, iHeight);
            }
        }
        return new Size(activity.getResources().getDisplayMetrics().widthPixels, activity.getResources().getDisplayMetrics().heightPixels);
    }

    public final x c() {
        ComponentCallbacks2 componentCallbacks2 = this.f27503q;
        if (componentCallbacks2 instanceof x) {
            return (x) componentCallbacks2;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void callDynamicModule(Method method, ic.c cVar, Object[] objArr) {
        this.f27503q.runOnUiThread(new e(method, cVar, objArr));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void closeWindow(Intent intent) {
        this.f27503q.runOnUiThread(new gc.g(intent, this));
    }

    public final void d(WxaLiteAppStartReport wxaLiteAppStartReport) {
        if (this.C) {
            return;
        }
        this.C = true;
        LiteAppReporter liteAppReporter = wxaLiteAppStartReport.I;
        if (liteAppReporter != null) {
            WxaLiteAppStartReport.a(liteAppReporter, wxaLiteAppStartReport);
        }
        try {
            String strB = wxaLiteAppStartReport.b();
            c.c("LiteApp.WxaLiteAppWidgetAdapter", "reportStartLiteApp %s", strB);
            LiteAppCenter.IWxaLiteAppCallback iWxaLiteAppCallback = LiteAppCenter.mCallback;
            if (iWxaLiteAppCallback != null) {
                iWxaLiteAppCallback.dataReporting("startLiteAppTimeLine", strB, wxaLiteAppStartReport.f27524d);
            }
        } catch (Exception e16) {
            c.b("LiteApp.WxaLiteAppWidgetAdapter", e16.toString(), new Object[0]);
        }
    }

    public final void e() throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        Activity activity = this.f27503q;
        LiteAppCenter.LiteAppViewportMetrics viewportMetrics = LiteAppCenter.getViewportMetrics(activity);
        if (viewportMetrics == null) {
            Point pointD = u.d(activity);
            Point pointC = u.c(activity);
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            int iB = tc.n.b(activity, this.K);
            int iE = tc.n.e(activity);
            LiteAppCenter.LiteAppViewportMetrics liteAppViewportMetrics = new LiteAppCenter.LiteAppViewportMetrics();
            liteAppViewportMetrics.width = pointD.x;
            liteAppViewportMetrics.height = pointD.y;
            liteAppViewportMetrics.deviceWidth = pointC.x;
            liteAppViewportMetrics.deviceHeight = pointC.y;
            liteAppViewportMetrics.statusBarHeight = iE;
            liteAppViewportMetrics.actionBarHeight = 48;
            liteAppViewportMetrics.navigationBarHeight = iB;
            liteAppViewportMetrics.densityDpi = displayMetrics.densityDpi;
            liteAppViewportMetrics.density = displayMetrics.density;
            liteAppViewportMetrics.inMultiWindowMode = activity.isInMultiWindowMode();
            liteAppViewportMetrics.multiWindowWidth = b().getWidth();
            liteAppViewportMetrics.multiWindowHeight = b().getHeight();
            viewportMetrics = liteAppViewportMetrics;
        }
        c.c("LiteApp.WxaLiteAppWidgetAdapter", "setDisplayParams viewportMetrics " + viewportMetrics, new Object[0]);
        int i16 = viewportMetrics.deviceWidth;
        int i17 = viewportMetrics.deviceHeight;
        double d16 = i16;
        int i18 = viewportMetrics.width;
        if (d16 > i18 * 1.7d) {
            i16 = i18;
        }
        if (viewportMetrics.inMultiWindowMode) {
            i16 = viewportMetrics.multiWindowWidth;
            i17 = viewportMetrics.multiWindowHeight;
            c.c("LiteApp.WxaLiteAppWidgetAdapter", "in MultiWindowMode", new Object[0]);
        }
        int i19 = viewportMetrics.navigationBarHeight;
        int i26 = viewportMetrics.statusBarHeight;
        boolean z16 = this.f27511y;
        boolean z17 = activity.getResources().getConfiguration().orientation == 2;
        this.f27511y = z17;
        if (z17 == z16 && i16 == this.I && i17 == this.f27492J && i26 == this.L && i19 == this.K) {
            return;
        }
        this.I = i16;
        this.f27492J = i17;
        this.L = i26;
        this.K = i19;
        int i27 = this.f27493d;
        if (!z17 || viewportMetrics.width <= viewportMetrics.height * 1.2d) {
            int i28 = this.E;
            LiteAppCenter.setSafeAreaInsets(i27, 0.0f, i28 != 0 ? i26 / viewportMetrics.density : 0.0f, 0.0f, (i28 == 3 || i28 == 4) ? i19 / viewportMetrics.density : 0.0f, false);
        } else {
            float f16 = i26;
            float f17 = viewportMetrics.density;
            LiteAppCenter.setSafeAreaInsets(i27, f16 / f17, 0.0f, i19 / f17, 0.0f, false);
            i19 = 0;
            i26 = 0;
        }
        float f18 = i26;
        float f19 = viewportMetrics.density;
        float f26 = i19;
        LiteAppCenter.setSystemBarHeight(i27, f18 / f19, f26 / f19, false);
        float f27 = viewportMetrics.density;
        LiteAppCenter.setDisplayParams(i27, i16 / f27, i17 / f27, viewportMetrics.deviceWidth / f27, viewportMetrics.deviceHeight / f27, viewportMetrics.densityDpi, f27, viewportMetrics.actionBarHeight / f27, f18 / f27, f26 / f27);
        c.c("LiteApp.WxaLiteAppWidgetAdapter", "updateLvCppDisplayParams SetDisplayParams w=" + i16 + " h=" + i17 + " screen=" + viewportMetrics.deviceWidth + ',' + viewportMetrics.deviceHeight + " densityDpi=" + viewportMetrics.densityDpi + " density=" + viewportMetrics.density + " title=" + viewportMetrics.actionBarHeight + " statusBar=" + i26 + " navigationBar=" + i19, new Object[0]);
    }

    public final void f(int i16) {
        Window window;
        View decorView;
        View decorView2;
        this.E = i16;
        c.c("LiteApp.WxaLiteAppWidgetAdapter", "setWindowFlags mFlags=" + this.E + " mWindowFlags=" + this.F, new Object[0]);
        int i17 = this.F;
        Activity activity = this.f27503q;
        if (i17 > 0) {
            Window window2 = activity.getWindow();
            if (window2 != null) {
                window2.clearFlags(this.F);
            }
            this.F = -1;
        }
        Window window3 = activity.getWindow();
        int systemUiVisibility = (window3 == null || (decorView2 = window3.getDecorView()) == null) ? 1792 : decorView2.getSystemUiVisibility();
        if (i16 == 2) {
            systemUiVisibility |= 4100;
        } else if (i16 == 4) {
            systemUiVisibility |= 4102;
        }
        if (activity.getWindow() != null) {
            Window window4 = activity.getWindow();
            if ((window4 != null ? window4.getDecorView() : null) == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                return;
            }
            decorView.setSystemUiVisibility(systemUiVisibility);
        }
    }

    @Override // sf5.b
    public Object getActivity() {
        return this;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getAppUuid() {
        return this.f27493d;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Context getCurrentContext() {
        return this.f27503q;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public long getDataUuid() {
        return 0L;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public Bundle getExtraData() {
        return new Bundle();
    }

    @Override // sf5.b
    /* renamed from: getFlutterEngineId, reason: from getter */
    public int getF27495f() {
        return this.f27495f;
    }

    @Override // sf5.b
    public String getFlutterViewId() {
        return String.valueOf(this.f27493d);
    }

    @Override // sf5.b
    public String getFlutterViewName() {
        return String.valueOf(this.B);
    }

    @Override // sf5.b
    /* renamed from: getFlutterViewParams, reason: from getter */
    public Map getD() {
        return this.D;
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public LiteAppCenter.SystemInfo getSystemInfo() {
        LiteAppCenter.SystemInfo systemInfo = LiteAppCenter.mCallback.getSystemInfo();
        systemInfo.appId = this.f27496g;
        systemInfo.isHalfScreen = false;
        return systemInfo;
    }

    @Override // com.tencent.liteapp.ui.a
    /* renamed from: getWxaLiteAppActivity, reason: from getter */
    public Activity getF27503q() {
        return this.f27503q;
    }

    @Override // com.tencent.liteapp.ui.a
    public void h1(Map map) {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public boolean hasCutOut() {
        return u.e(this.f27503q, false);
    }

    @Override // com.tencent.liteapp.ui.a
    public void hideKeyboard() {
        View currentFocus;
        Activity activity = this.f27503q;
        Object systemService = activity.getSystemService("input_method");
        o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    @Override // com.tencent.liteapp.ui.a
    public void i() {
        f(this.G);
    }

    @Override // com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
    }

    @Override // com.tencent.liteapp.ui.a, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(boolean z16) {
        this.f27503q.runOnUiThread(new k(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckBaseLibSumFail(String str, List list) {
        if (c() != null) {
            o.d(str);
            LiteAppReporter reporter = this.f27506t.I;
            o.f(reporter, "reporter");
            ((i) ((g0) n0.c(g0.class))).getClass();
            p.f135520a.f(reporter);
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCheckSumFail(String str, List list) throws Throwable {
        if (c() != null) {
            o.d(str);
            LiteAppReporter reporter = this.f27506t.I;
            o.f(reporter, "reporter");
            ((i) ((g0) n0.c(g0.class))).getClass();
            z0.r().A(str, reporter);
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onCreateLitePageViewFinish(LiteAppCenter.PageInfo pageInfo) throws IllegalAccessException, Resources.NotFoundException, InstantiationException, ClassNotFoundException {
        c.c("LiteApp.WxaLiteAppWidgetAdapter", "onCreateLitePageViewFinish appUuid: " + this.f27493d, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f27506t;
        wxaLiteAppStartReport.E = jCurrentTimeMillis - wxaLiteAppStartReport.D;
        o.d(pageInfo);
        wxaLiteAppStartReport.C = pageInfo.success;
        wxaLiteAppStartReport.F = System.currentTimeMillis() - wxaLiteAppStartReport.f27529i;
        wxaLiteAppStartReport.f27543z = pageInfo.isPreload;
        if (wxaLiteAppStartReport.G != 0) {
            d(wxaLiteAppStartReport);
        }
        this.B = pageInfo;
        Map map = this.D;
        map.put("activityId", Long.valueOf(pageInfo.appUuid));
        map.put("appId", pageInfo.appId);
        map.put("appPtr", Long.valueOf(pageInfo.appPtr));
        map.put("pageViewId", Long.valueOf(pageInfo.pageId));
        map.put("basePath", pageInfo.basePath);
        map.put("pageRenderPtr", Long.valueOf(pageInfo.renderId));
        map.put("flags", Integer.valueOf(pageInfo.flags));
        map.put(oa.b.SUCCESS, Integer.valueOf(pageInfo.success));
        map.put("pageOrientation", Integer.valueOf(pageInfo.pageOrientation));
        map.put("startTime", Long.valueOf(System.currentTimeMillis()));
        int i16 = pageInfo.flags;
        int i17 = pageInfo.pageOrientation;
        setFlags(i16);
        setPageOrientation(i17);
        e();
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void onShowPageTimeStamp(long j16, LiteAppCenter.PageShowInfo info) {
        o.g(info, "info");
        long j17 = info.timestamp;
        WxaLiteAppStartReport wxaLiteAppStartReport = this.f27506t;
        wxaLiteAppStartReport.G = j17 - wxaLiteAppStartReport.f27529i;
        if (wxaLiteAppStartReport.F != 0) {
            d(wxaLiteAppStartReport);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new l(this), 1000L);
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        Window window;
        Window window2;
        Window window3;
        com.tencent.liteapp.ui.j jVar;
        o.g(source, "source");
        o.g(event, "event");
        c.c("LiteApp.WxaLiteAppWidgetAdapter", "onStateChanged source: " + source + ", event: " + event.name(), new Object[0]);
        int i16 = gc.d.f237191a[event.ordinal()];
        if (i16 != 2) {
            if (i16 != 3) {
                if (i16 == 4 && (jVar = this.f27508v) != null) {
                    jVar.c();
                    return;
                }
                return;
            }
            com.tencent.liteapp.ui.j jVar2 = this.f27508v;
            if (jVar2 != null) {
                jVar2.c();
            }
            if (!this.H || (window3 = this.f27503q.getWindow()) == null) {
                return;
            }
            window3.clearFlags(128);
            return;
        }
        com.tencent.liteapp.ui.j jVar3 = this.f27508v;
        if (jVar3 != null) {
            if (jVar3.f27696g == null) {
                c.e("LiteApp.KeyboardHeightProvider", "start: activity is null", new Object[0]);
            } else {
                if ((jVar3.f27696g.getWindow().getAttributes().softInputMode & 240) != 48) {
                    c.e("LiteApp.KeyboardHeightProvider", "start: activity soft input should be adjust nothing", new Object[0]);
                    jVar3.f27700k = false;
                } else {
                    jVar3.f27700k = true;
                }
                if (jVar3.f27695f == null) {
                    jVar3.f27695f = jVar3.f27696g.findViewById(R.id.content);
                }
                c.c("LiteApp.KeyboardHeightProvider", "start: version:%s", 31);
                int i17 = Build.VERSION.SDK_INT;
                if (i17 >= 31) {
                    if (i17 >= 30) {
                        Set set = f.f27672a;
                        Activity activity = jVar3.f27696g;
                        if (activity == null) {
                            c.b("LiteApp.KeyBoardHeightProviderUtil", "register: NPE", new Object[0]);
                        } else {
                            StringBuilder sb6 = new StringBuilder("register: activity:");
                            sb6.append(activity);
                            sb6.append(" , observer: ");
                            sb6.append(jVar3);
                            sb6.append(" , hasWindowFocus: ");
                            sb6.append(activity.hasWindowFocus());
                            sb6.append("  isFinishing:");
                            sb6.append(activity.isFinishing());
                            sb6.append(" decorView:");
                            Window window4 = activity.getWindow();
                            sb6.append(window4 != null ? window4.getDecorView() : null);
                            sb6.append(" observer.getActivity:");
                            sb6.append(jVar3.a());
                            c.c("LiteApp.KeyBoardHeightProviderUtil", sb6.toString(), new Object[0]);
                            f.f27672a.add(jVar3);
                            Activity activityA = jVar3.a();
                            if (activityA == null || (window2 = activityA.getWindow()) == null) {
                                c.b("LiteApp.KeyBoardHeightProviderUtil", "setOnApplyWindowInsetsListener fail", new Object[0]);
                            } else {
                                View decorView = window2.getDecorView();
                                o.f(decorView, "getDecorView(...)");
                                decorView.post(new com.tencent.liteapp.ui.d(window2, activity));
                            }
                        }
                    }
                } else if (jVar3.f27695f != null) {
                    c.c("LiteApp.KeyboardHeightProvider", "start: %s, %s", Boolean.valueOf(jVar3.f27699j), jVar3.f27695f.getWindowToken());
                    if (!jVar3.f27699j && jVar3.f27695f.getWindowToken() != null && !jVar3.f27696g.isFinishing()) {
                        jVar3.f27699j = true;
                        LinearLayout linearLayout = new LinearLayout(jVar3.f27696g);
                        jVar3.f27692c = linearLayout;
                        linearLayout.setBackgroundColor(0);
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1003, 131096, 1);
                        layoutParams.width = 0;
                        layoutParams.height = -1;
                        layoutParams.gravity = 8388659;
                        layoutParams.softInputMode = 16;
                        layoutParams.setTitle("KeyboardWindow@" + jVar3.hashCode());
                        try {
                            jVar3.f27696g.getWindowManager().addView(jVar3.f27692c, layoutParams);
                        } catch (Exception e16) {
                            c.b("LiteApp.KeyboardHeightProvider", e16.toString(), new Object[0]);
                            jVar3.f27699j = false;
                            jVar3.f27692c = null;
                        }
                        if (jVar3.f27699j) {
                            jVar3.f27692c.getViewTreeObserver().addOnGlobalLayoutListener(jVar3.f27697h);
                            jVar3.f27695f.getViewTreeObserver().addOnGlobalLayoutListener(jVar3.f27698i);
                        }
                        jVar3.f27701l = 0;
                        jVar3.f27702m = 0;
                        if ((jVar3.f27696g.getWindow().getAttributes().softInputMode & 240) != 48) {
                            c.e("LiteApp.KeyboardHeightProvider", "start: activity soft input should be adjust nothing", new Object[0]);
                            jVar3.f27700k = false;
                        } else {
                            jVar3.f27700k = true;
                        }
                    }
                }
            }
        }
        if (!this.H || (window = this.f27503q.getWindow()) == null) {
            return;
        }
        window.addFlags(128);
    }

    @Override // com.tencent.liteapp.ui.a
    public void r6() {
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void rightGestureEvent(String str, boolean z16) throws JSONException {
        String str2 = z16 ? "gesture" : "backpress";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_REASON, str2);
        } catch (JSONException unused) {
        }
        long j16 = this.f27493d;
        o.d(str);
        LiteAppCenter.publishGlobalEvent(j16, Long.parseLong(str), "app.rightGesture", jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setFlags(int i16) {
        c.c("LiteApp.WxaLiteAppWidgetAdapter", "setFlags " + i16 + " old=" + this.E, new Object[0]);
        if (this.E == i16) {
            return;
        }
        this.f27503q.runOnUiThread(new gc.m(this, i16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setForbidRightGestureEnable(boolean z16) {
        this.f27503q.runOnUiThread(new gc.o(this, new WxaLiteAppWidgetSetForbidRightGestureEnableMessage(this.f27493d, z16), z16));
    }

    @Override // com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
        StringBuilder sb6 = new StringBuilder("setIsPopGestureEnable : ");
        boolean z17 = !z16;
        sb6.append(z17);
        c.c("LiteApp.WxaLiteAppWidgetAdapter", sb6.toString(), new Object[0]);
        this.f27501o.updatePopGestureEnable(new WxaLiteAppWidgetUpdatePopGestureEnableMessage(this.f27493d, z17), new h(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setKeepScreenOn(boolean z16) {
        this.f27503q.runOnUiThread(new gc.p(this, z16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setPageOrientation(int i16) {
        this.f27503q.runOnUiThread(new q(this, i16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setScreenshotEnabled(boolean z16) {
        this.f27503q.runOnUiThread(new r(z16, this));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void setStatusBarHidden(boolean z16) {
        int i16 = this.E;
        if (i16 == 2 || i16 == 4) {
            return;
        }
        int i17 = z16 ? 5892 : 1792;
        Activity activity = this.f27503q;
        if (activity.getWindow() != null) {
            Window window = activity.getWindow();
            if ((window != null ? window.getDecorView() : null) != null) {
                activity.runOnUiThread(new s(this, i17));
            }
        }
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void showPage(LiteAppCenter.PageInfo pageInfo) {
        if (pageInfo != null) {
            this.B = pageInfo;
            this.f27503q.runOnUiThread(new t(this, pageInfo));
        }
    }

    @Override // com.tencent.liteapp.ui.a
    public void v() {
        this.G = this.E;
        f(4);
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateLong(long j16) {
        this.f27503q.runOnUiThread(new gc.v(this, j16));
    }

    @Override // com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void vibrateShort(long j16, int i16) {
        this.f27503q.runOnUiThread(new w(this, j16, i16));
    }

    public /* synthetic */ WxaLiteAppWidgetAdapter(int i16, int i17, int i18, String str, String str2, String str3, String str4, String str5, WxaLiteAppWidgetFlutterPluginApi wxaLiteAppWidgetFlutterPluginApi, Context context, FlutterEngine flutterEngine, Activity activity, Object obj, BinaryMessenger binaryMessenger, WxaLiteAppStartReport wxaLiteAppStartReport, PluginRegistry pluginRegistry, int i19, kotlin.jvm.internal.i iVar) {
        this(i16, i17, i18, str, (i19 & 16) != 0 ? "" : str2, (i19 & 32) != 0 ? "" : str3, str4, str5, wxaLiteAppWidgetFlutterPluginApi, context, flutterEngine, activity, obj, binaryMessenger, wxaLiteAppStartReport, pluginRegistry);
    }
}
