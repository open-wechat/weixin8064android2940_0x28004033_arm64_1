package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.platform.window.WxaWindowLayoutParams;
import com.tencent.mm.plugin.appbrand.ui.ma;
import com.tencent.mm.plugin.appbrand.utils.m3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.n9;
import g4.a1;
import g4.o1;
import java.lang.reflect.Proxy;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class r0 implements nb1.g {

    /* renamed from: e */
    public m0 f82550e;

    /* renamed from: f */
    public j f82551f;

    /* renamed from: g */
    public WindowInsets f82552g;

    /* renamed from: h */
    public DisplayMetrics f82553h;

    /* renamed from: i */
    public g f82554i;

    /* renamed from: n */
    public boolean f82556n;

    /* renamed from: o */
    public boolean f82557o;

    /* renamed from: d */
    public Context f82549d = new MutableContextWrapper(a3.f181960a);

    /* renamed from: m */
    public final WindowAndroidActivityImpl$ActivityLifecycleMonitor f82555m = new WindowAndroidActivityImpl$ActivityLifecycleMonitor(this);

    /* renamed from: p */
    public final Rect[] f82558p = new Rect[4];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003d  */
    /* JADX WARN: Type inference failed for: r4v8, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.DisplayMetrics s(android.app.Activity r4) {
        /*
            if (r4 == 0) goto L7
            android.view.Display r0 = com.tencent.mm.plugin.appbrand.platform.window.activity.a.a(r4)
            goto L16
        L7:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
        L16:
            android.util.DisplayMetrics r1 = new android.util.DisplayMetrics
            r1.<init>()
            if (r4 == 0) goto L3d
            android.view.Window r2 = r4.getWindow()
            android.view.View r2 = r2.getDecorView()
            java.util.WeakHashMap r3 = g4.o1.f235921a
            g4.v2 r2 = g4.e1.a(r2)
            if (r2 == 0) goto L3d
            r0.getRealMetrics(r1)
            r4 = 2
            x3.d r4 = r2.a(r4)
            int r4 = r4.f419671d
            int r0 = r1.heightPixels
            int r0 = r0 - r4
            r1.heightPixels = r0
            goto L72
        L3d:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 < r3) goto L6f
            r0.getRealMetrics(r1)
            if (r4 == 0) goto L49
            goto L4b
        L49:
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L4b:
            java.lang.Object r0 = u3.j.f369215a
            java.lang.Class<android.view.WindowManager> r0 = android.view.WindowManager.class
            java.lang.Object r4 = u3.f.b(r4, r0)
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            if (r4 == 0) goto L72
            android.view.WindowMetrics r4 = r4.getCurrentWindowMetrics()
            android.view.WindowInsets r4 = r4.getWindowInsets()
            int r0 = android.view.WindowInsets.Type.navigationBars()
            android.graphics.Insets r4 = r4.getInsets(r0)
            int r4 = r4.bottom
            int r0 = r1.heightPixels
            int r0 = r0 - r4
            r1.heightPixels = r0
            goto L72
        L6f:
            r0.getMetrics(r1)
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.platform.window.activity.r0.s(android.app.Activity):android.util.DisplayMetrics");
    }

    @Override // nb1.g
    public void G1(WxaWindowLayoutParams wxaWindowLayoutParams, AppBrandRuntime appBrandRuntime) {
        com.tencent.mm.plugin.appbrand.widget.q qVar = appBrandRuntime.f70478r;
        if ((qVar instanceof com.tencent.mm.plugin.appbrand.widget.c) && !appBrandRuntime.t0()) {
            ((com.tencent.mm.plugin.appbrand.widget.c) qVar).setWxaLayoutParams(wxaWindowLayoutParams);
            return;
        }
        com.tencent.mm.plugin.appbrand.widget.q qVar2 = appBrandRuntime.f70478r;
        qVar2.setLayoutParams(wxaWindowLayoutParams);
        qVar2.setScaleX(wxaWindowLayoutParams.f82474a);
        qVar2.setScaleY(wxaWindowLayoutParams.f82474a);
    }

    @Override // nb1.g
    public boolean H2() {
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        nb1.g gVar = (nb1.g) obj;
        if (gVar == null) {
            return -1;
        }
        return (this == gVar || ((gVar instanceof r0) && r() == ((r0) gVar).r())) ? 0 : -1;
    }

    @Override // nb1.g, nb1.p
    public nb1.k createFullscreenHandler(nb1.i iVar) {
        return new i(this, iVar);
    }

    @Override // nb1.p
    public boolean forceLightMode() {
        return false;
    }

    @Override // nb1.g
    public final Context getContext() {
        return this.f82549d;
    }

    @Override // nb1.g
    public nb1.e getNavigationBar() {
        int iA = n9.a(this.f82549d);
        if (iA <= 0) {
            return null;
        }
        nb1.e eVar = new nb1.e();
        eVar.f309619a = iA;
        return eVar;
    }

    @Override // nb1.g
    public Rect getSafeAreaInsets() {
        Rect rectU;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int rotation = -1;
        try {
            Activity activityR = r();
            if (activityR == null) {
                m2.e("Luggage.WXA.WindowAndroidActivityImpl", "getSafeAreaInsets with NULL activity", null);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(Looper.getMainLooper() == Looper.myLooper());
                objArr[1] = -1;
                objArr[2] = Long.valueOf(jElapsedRealtime2);
                m2.j("Luggage.WXA.WindowAndroidActivityImpl", "getSafeAreaInsets forMainThread:%b, rotation:%d cost:%dms", objArr);
                return null;
            }
            if (activityR.getWindow() == null) {
                m2.e("Luggage.WXA.WindowAndroidActivityImpl", "getSafeAreaInsets will NULL window", null);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                Object[] objArr2 = new Object[3];
                objArr2[0] = Boolean.valueOf(Looper.getMainLooper() == Looper.myLooper());
                objArr2[1] = -1;
                objArr2[2] = Long.valueOf(jElapsedRealtime3);
                m2.j("Luggage.WXA.WindowAndroidActivityImpl", "getSafeAreaInsets forMainThread:%b, rotation:%d cost:%dms", objArr2);
                return null;
            }
            rotation = a.a(activityR).getRotation();
            synchronized (this.f82558p) {
                rectU = this.f82558p[rotation];
                if (rectU == null) {
                    rectU = u(activityR, rotation);
                    this.f82558p[rotation] = rectU;
                }
            }
            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            Object[] objArr3 = new Object[3];
            objArr3[0] = Boolean.valueOf(Looper.getMainLooper() == Looper.myLooper());
            objArr3[1] = Integer.valueOf(rotation);
            objArr3[2] = Long.valueOf(jElapsedRealtime4);
            m2.j("Luggage.WXA.WindowAndroidActivityImpl", "getSafeAreaInsets forMainThread:%b, rotation:%d cost:%dms", objArr3);
            return rectU;
        } catch (Throwable th6) {
            long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            Object[] objArr4 = new Object[3];
            objArr4[0] = Boolean.valueOf(Looper.getMainLooper() == Looper.myLooper());
            objArr4[1] = Integer.valueOf(rotation);
            objArr4[2] = Long.valueOf(jElapsedRealtime5);
            m2.j("Luggage.WXA.WindowAndroidActivityImpl", "getSafeAreaInsets forMainThread:%b, rotation:%d cost:%dms", objArr4);
            throw th6;
        }
    }

    @Override // nb1.p
    public float getScale() {
        return 1.0f;
    }

    @Override // nb1.p
    public nb1.f getStatusBar() {
        WindowInsets windowInsetsB;
        int iD;
        Activity activityR = r();
        if (activityR != null) {
            windowInsetsB = ck.b(activityR);
            this.f82552g = windowInsetsB;
        } else {
            windowInsetsB = this.f82552g;
            if (windowInsetsB == null) {
                windowInsetsB = null;
            }
        }
        if (windowInsetsB != null) {
            iD = windowInsetsB.getStableInsetTop();
        } else {
            Context context = this.f82549d;
            kotlin.jvm.internal.o.g(context, "context");
            ue.z zVar = ue.y.f372556b;
            iD = zVar != null ? zVar.d(context) : eo.j0.a(context, 0);
        }
        nb1.f fVar = new nb1.f();
        fVar.f309620a = iD;
        if (r() != null) {
            fVar.f309621b = ma.j(r()) ? 8 : 0;
        }
        return fVar;
    }

    @Override // nb1.g, nb1.p
    public DisplayMetrics getVDisplayMetrics() {
        DisplayMetrics displayMetricsS = s(r());
        this.f82553h = displayMetricsS;
        return displayMetricsS;
    }

    public Context h() {
        return this.f82549d;
    }

    @Override // nb1.g
    public ViewGroup.LayoutParams i3(AppBrandRuntime appBrandRuntime) {
        com.tencent.mm.plugin.appbrand.widget.q qVar = appBrandRuntime.f70478r;
        return (!(qVar instanceof com.tencent.mm.plugin.appbrand.widget.c) || appBrandRuntime.t0()) ? appBrandRuntime.f70478r.getLayoutParams() : ((com.tencent.mm.plugin.appbrand.widget.c) qVar).getWxaLayoutParams();
    }

    @Override // nb1.g
    public boolean isInMultiWindowMode() {
        Activity activityR = r();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return activityR != null && activityR.isInMultiWindowMode();
    }

    @Override // nb1.p
    public final boolean isLargeScreenWindow() {
        return m3.b(this.f82549d);
    }

    public boolean q() {
        return false;
    }

    @Override // nb1.g
    public void q6(int i16, AppBrandRuntime appBrandRuntime) {
        boolean z16 = i16 == 0 || (i16 >> 24) != 0;
        Activity activityR = r();
        if (activityR == null) {
            return;
        }
        activityR.getWindow().setBackgroundDrawable(z16 ? new ColorDrawable(0) : new ColorDrawable(i16));
    }

    public final Activity r() {
        return mt4.a.a(this.f82549d);
    }

    @Override // nb1.g, nb1.p
    public void setSoftOrientation(String str) {
    }

    @Override // nb1.g
    public void setWindowDescription(nb1.d dVar) {
        if (r() == null || dVar == null) {
            return;
        }
        try {
            Activity activityR = r();
            int i16 = dVar.f309618c;
            activityR.setTaskDescription(new ActivityManager.TaskDescription(dVar.f309616a, dVar.f309617b, Color.rgb(Color.red(i16), Color.green(i16), Color.blue(i16))));
        } catch (Exception e16) {
            m2.e("Luggage.WXA.WindowAndroidActivityImpl", "setWindowDescription try1 e=%s", e16);
            try {
                r().setTaskDescription(new ActivityManager.TaskDescription(dVar.f309616a, dVar.f309617b, Color.rgb(Color.red(-16777216), Color.green(-16777216), Color.blue(-16777216))));
            } catch (Exception e17) {
                m2.e("Luggage.WXA.WindowAndroidActivityImpl", "setWindowDescription try2 e=%s", e17);
            }
        }
    }

    @Override // nb1.g, nb1.p
    public boolean shouldInLargeScreenCompatMode() {
        return false;
    }

    @Override // nb1.g, nb1.p
    /* renamed from: t */
    public j getOrientationHandler() {
        j jVar = this.f82551f;
        if (jVar == null || ((jVar instanceof q) && ((q) jVar).f82543c != r())) {
            j jVar2 = this.f82551f;
            if (jVar2 != null) {
                jVar2.release();
            }
            this.f82551f = new q(this);
        }
        return this.f82551f;
    }

    public final Rect u(Activity activity, int i16) {
        int width;
        int height;
        WindowInsets windowInsets;
        View decorView = activity.getWindow().getDecorView();
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.c(decorView)) {
            View decorView2 = activity.getWindow().getDecorView();
            width = decorView2.getWidth();
            height = decorView2.getHeight();
        } else {
            width = getVDisplayMetrics().widthPixels;
            height = getVDisplayMetrics().heightPixels;
        }
        if (!this.f82550e.a()) {
            return new Rect(0, 0, width, height);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            n0 n0Var = (n0) this.f82550e;
            synchronized (n0Var.f82512b) {
                windowInsets = n0Var.f82516f[i16];
            }
            if (windowInsets != null) {
                DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                if (displayCutout != null) {
                    return new Rect(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), width - displayCutout.getSafeInsetRight(), height - displayCutout.getSafeInsetBottom());
                }
                m2.e("Luggage.WXA.WindowAndroidActivityImpl", "getSafeAreaGuarded api28 NULL getDisplayCutout, fallback impl", null);
            }
        }
        int iC = this.f82550e.c();
        return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? new Rect(0, 0, width, height) : new Rect(0, 0, width - iC, height) : new Rect(0, 0, width, height - iC) : new Rect(iC, 0, width, height) : new Rect(0, iC, width, height);
    }

    public boolean w() {
        return r() != null && this.f82557o;
    }

    public boolean x() {
        return r() != null && this.f82556n;
    }

    public final void y(Context context) {
        m0 n0Var;
        if (this.f82549d == context) {
            return;
        }
        if (q()) {
            m2.j("Luggage.WXA.WindowAndroidActivityImpl", "resetContext, this:%s, new:%s, old:%s, stack:%s", getClass().getName(), context, this.f82549d, Log.getStackTraceString(new Throwable()));
        }
        this.f82549d = context;
        Activity activityR = r();
        if (activityR == null) {
            n0Var = (m0) Proxy.newProxyInstance(m0.class.getClassLoader(), new Class[]{m0.class}, new l0());
        } else {
            n0Var = Build.VERSION.SDK_INT >= 28 ? new n0(activityR) : new q0(activityR);
        }
        this.f82550e = n0Var;
        getOrientationHandler();
        Activity activityR2 = r();
        if (activityR2 != null) {
            this.f82552g = ck.b(activityR2);
        }
        this.f82553h = null;
        this.f82557o = false;
        this.f82556n = false;
        this.f82555m.a(context);
    }
}
