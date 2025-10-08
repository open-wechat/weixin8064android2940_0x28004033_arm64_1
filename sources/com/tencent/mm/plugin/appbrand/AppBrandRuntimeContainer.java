package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.app.Application;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* loaded from: classes8.dex */
public class AppBrandRuntimeContainer<RUNTIME extends AppBrandRuntime> extends com.tencent.mm.plugin.appbrand.platform.window.activity.r0 implements xb {

    /* renamed from: q */
    public final FrameLayout f70513q;

    /* renamed from: r */
    public final LinkedList f70514r;

    /* renamed from: s */
    public final HashMap f70515s;

    /* renamed from: t */
    public com.tencent.mm.plugin.appbrand.task.z0 f70516t;

    /* renamed from: u */
    public final Class f70517u;

    /* renamed from: x */
    public com.tencent.mm.plugin.appbrand.widget.input.g1 f70520x;

    /* renamed from: y */
    public Application.ActivityLifecycleCallbacks f70521y;

    /* renamed from: v */
    public boolean f70518v = false;

    /* renamed from: w */
    public boolean f70519w = false;

    /* renamed from: z */
    public final ec f70522z = new p4(this);

    public AppBrandRuntimeContainer(com.tencent.mm.plugin.appbrand.task.z0 z0Var, Class cls) {
        com.tencent.mm.plugin.appbrand.ui.a8 a8Var = (com.tencent.mm.plugin.appbrand.ui.a8) z0Var;
        y(com.tencent.mm.plugin.appbrand.ui.y6.b(a8Var.f84283a));
        this.f70514r = new LinkedList();
        this.f70515s = new HashMap();
        a8Var.getClass();
        boolean z16 = AppBrandUI.X;
        FrameLayout frameLayout = (FrameLayout) a8Var.f84283a.f85090i;
        this.f70513q = frameLayout;
        this.f70516t = z0Var;
        this.f70517u = cls;
        frameLayout.setOnSystemUiVisibilityChangeListener(new q4(this));
        com.tencent.mm.plugin.appbrand.platform.window.activity.w wVarC = com.tencent.mm.plugin.appbrand.platform.window.activity.w.c(r());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDeviceOrientationHandler", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        synchronized (wVarC) {
            wVarC.f82575d = false;
        }
        Application application = (Application) this.f82549d.getApplicationContext();
        r4 r4Var = new r4(this);
        this.f70521y = r4Var;
        application.registerActivityLifecycleCallbacks(r4Var);
    }

    public AppBrandRuntime B(AppBrandInitConfig appBrandInitConfig) {
        Class cls = this.f70517u;
        return (AppBrandRuntime) new hn5.b(cls, cls).d(this).f263458b;
    }

    public final void D(String str) {
        Iterator it = this.f70514r.iterator();
        while (it.hasNext()) {
            AppBrandRuntime appBrandRuntime = (AppBrandRuntime) it.next();
            if (str == null || !str.equals(appBrandRuntime.f70470m)) {
                it.remove();
                appBrandRuntime.f70478r.setVisibility(8);
                this.f70515s.put(appBrandRuntime.f70470m, appBrandRuntime);
                appBrandRuntime.E0();
                if (!appBrandRuntime.o0()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "detachCurrentStack, rt(%s).initialized()=false, just destroy", appBrandRuntime.f70470m);
                    M(appBrandRuntime);
                } else if (appBrandRuntime.U) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "detachCurrentStack, rt(%s).isResumed()=true, make it pause", appBrandRuntime.f70470m);
                    appBrandRuntime.I();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "detachCurrentStack, exclude appId(%s)", str);
            }
        }
    }

    public AppBrandRuntime E(String str) {
        Iterator it = this.f70514r.iterator();
        while (it.hasNext()) {
            AppBrandRuntime appBrandRuntime = (AppBrandRuntime) it.next();
            if (appBrandRuntime.f70470m.equals(str)) {
                return appBrandRuntime;
            }
        }
        return (AppBrandRuntime) this.f70515s.get(str);
    }

    public boolean F(AppBrandRuntime appBrandRuntime) {
        return false;
    }

    public void G(AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, AppBrandInitConfig appBrandInitConfig) {
        P(appBrandRuntime2, false);
        Q(appBrandRuntime2);
        appBrandRuntime2.K();
        appBrandRuntime2.f70471n = appBrandRuntime;
        appBrandRuntime2.H(appBrandInitConfig);
        if (appBrandRuntime != null) {
            appBrandRuntime.I();
            appBrandRuntime2.L();
        }
    }

    public void H(AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, AppBrandInitConfig appBrandInitConfig) {
        appBrandRuntime2.f70471n = appBrandRuntime;
        appBrandRuntime2.n0(appBrandInitConfig);
        this.f70514r.push(appBrandRuntime2);
        z(appBrandRuntime2.f70478r);
        if (appBrandRuntime != null) {
            appBrandRuntime.I();
        }
        appBrandRuntime2.z0();
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.r0, nb1.g
    public boolean H2() {
        return ((com.tencent.mm.plugin.appbrand.ui.a8) this.f70516t).f84283a.w7();
    }

    public void I() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "onResume tid = %d", Long.valueOf(Thread.currentThread().getId()));
        R(new w4(this));
    }

    public void J(AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, Runnable runnable) {
        Object[] objArr = new Object[2];
        objArr[0] = appBrandRuntime == null ? "null" : appBrandRuntime.f70470m;
        objArr[1] = appBrandRuntime2.f70470m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "onRuntimeClose entered, in.appId[%s], out.appId[%s]", objArr);
        runnable.run();
    }

    public final void L() {
        if (this.f70521y != null) {
            ((Application) this.f82549d.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f70521y);
            this.f70521y = null;
        }
        getOrientationHandler().release();
        this.f70516t = null;
    }

    public final void M(AppBrandRuntime appBrandRuntime) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "removeImpl entered appId[%s]", appBrandRuntime.f70470m);
        z4 z4Var = new z4(this, appBrandRuntime);
        if (m(appBrandRuntime)) {
            AppBrandRuntime appBrandRuntimeI = i(appBrandRuntime);
            J(appBrandRuntimeI, appBrandRuntime, new o4(this, appBrandRuntime, appBrandRuntimeI, z4Var));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "removeImpl appId[%s], not in runtime stack, just cleanup", appBrandRuntime.f70470m);
            z4Var.run();
        }
    }

    public void O(Exception exc) {
    }

    public final void P(AppBrandRuntime appBrandRuntime, boolean z16) {
        if (!this.f70514r.contains(appBrandRuntime) || z16) {
            this.f70514r.remove(appBrandRuntime);
            this.f70514r.push(appBrandRuntime);
            if (this.f70513q.indexOfChild(appBrandRuntime.f70478r) == -1) {
                z(appBrandRuntime.f70478r);
            }
            this.f70515s.remove(appBrandRuntime.f70470m);
        }
    }

    public final void Q(AppBrandRuntime appBrandRuntime) {
        LinkedList linkedList = this.f70514r;
        linkedList.remove(appBrandRuntime);
        linkedList.push(appBrandRuntime);
        appBrandRuntime.f70478r.setVisibility(0);
        FrameLayout frameLayout = this.f70513q;
        com.tencent.mm.plugin.appbrand.widget.q qVar = appBrandRuntime.f70478r;
        if (frameLayout.indexOfChild(qVar) == -1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeContainer", "bringRtViewToTop: such runtime view does not exist", null);
            return;
        }
        frameLayout.bringChildToFront(qVar);
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = this.f70520x;
        if (g1Var != null) {
            frameLayout.bringChildToFront(g1Var);
        }
    }

    public final void R(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else if (r() != null) {
            r().runOnUiThread(runnable);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeContainer", "runOnUiThread getActivity()==null", null);
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(runnable);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public RUNTIME getActiveRuntime() {
        return (RUNTIME) this.f70514r.peek();
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public int getStackSize() {
        return this.f70514r.size();
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.r0, nb1.g, nb1.p
    public final DisplayMetrics getVDisplayMetrics() {
        FrameLayout frameLayout = this.f70513q;
        if (!frameLayout.isLaidOut()) {
            return super.getVDisplayMetrics();
        }
        int measuredWidth = frameLayout.getMeasuredWidth();
        int measuredHeight = frameLayout.getMeasuredHeight();
        DisplayMetrics displayMetricsS = this.f82553h;
        if (displayMetricsS == null) {
            displayMetricsS = com.tencent.mm.plugin.appbrand.platform.window.activity.r0.s(r());
            this.f82553h = displayMetricsS;
        }
        if (measuredWidth > 0 && measuredHeight > 0) {
            displayMetricsS.widthPixels = measuredWidth;
            displayMetricsS.heightPixels = measuredHeight;
        }
        return displayMetricsS;
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public nb1.g getWindowAndroid() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public AppBrandRuntime i(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime == null) {
            throw new NullPointerException("Null runtime");
        }
        ListIterator listIterator = this.f70514r.listIterator();
        boolean z16 = false;
        while (listIterator.hasNext()) {
            AppBrandRuntime appBrandRuntime2 = (AppBrandRuntime) listIterator.next();
            if (appBrandRuntime2 == appBrandRuntime) {
                z16 = true;
            } else if (z16) {
                return appBrandRuntime2;
            }
        }
        if (z16) {
            return null;
        }
        throw new IllegalAccessError(String.format("Runtime not in stack %s", appBrandRuntime.f70470m));
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public void j(AppBrandRuntime appBrandRuntime, AppBrandInitConfig appBrandInitConfig) {
        if (appBrandInitConfig == null) {
            return;
        }
        r().runOnUiThread(new s4(this, appBrandRuntime, appBrandInitConfig));
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public final void k(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime == null) {
            return;
        }
        this.f70514r.remove(appBrandRuntime);
        this.f70515s.remove(appBrandRuntime.f70470m, appBrandRuntime);
        ViewParent parent = appBrandRuntime.f70478r.getParent();
        FrameLayout frameLayout = this.f70513q;
        if (parent == frameLayout) {
            frameLayout.removeView(appBrandRuntime.f70478r);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public void l(final AppBrandRuntime appBrandRuntime) {
        appBrandRuntime.e1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntimeContainer$$a
            @Override // java.lang.Runnable
            public final void run() {
                AppBrandRuntimeContainer appBrandRuntimeContainer = this.f70523d;
                appBrandRuntimeContainer.getClass();
                AppBrandRuntime appBrandRuntime2 = appBrandRuntime;
                if (appBrandRuntime2.f70464e == appBrandRuntimeContainer && appBrandRuntime2 == appBrandRuntimeContainer.getActiveRuntime()) {
                    if (appBrandRuntime2.X != null) {
                        return;
                    }
                    if (appBrandRuntimeContainer.f70519w || appBrandRuntimeContainer.x()) {
                        appBrandRuntime2.I();
                    }
                }
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public boolean m(AppBrandRuntime appBrandRuntime) {
        return appBrandRuntime != null && this.f70514r.contains(appBrandRuntime);
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public final void n(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime == null) {
            return;
        }
        R(new y4(this, appBrandRuntime));
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public void p(AppBrandRuntime appBrandRuntime, Object obj, Runnable runnable) {
        Activity activityR;
        if (appBrandRuntime == null || (activityR = r()) == null) {
            return;
        }
        activityR.runOnUiThread(new u4(this, appBrandRuntime, obj, runnable));
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.r0
    public boolean q() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.r0, nb1.g
    public void q6(int i16, AppBrandRuntime appBrandRuntime) {
        super.q6(i16, appBrandRuntime);
        View view = (View) appBrandRuntime.f70478r.getParent();
        if (view != null) {
            view.setBackgroundColor(i16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.r0
    public final boolean w() {
        return this.f70519w;
    }

    public final void z(com.tencent.mm.plugin.appbrand.widget.q qVar) {
        FrameLayout frameLayout = this.f70513q;
        int childCount = frameLayout.getChildCount();
        int i16 = 0;
        if (this.f70520x != null) {
            int childCount2 = frameLayout.getChildCount();
            if (childCount2 > 1 || (childCount2 == 1 && this.f70520x != null)) {
                i16 = childCount - 1;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeContainer", "attachRtViewToTree: name = [%s], index = [%d]", (String) qVar.getTag(), Integer.valueOf(i16));
        if (qVar.getParent() != null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            ((ViewGroup) qVar.getParent()).removeAllViews();
        }
        frameLayout.addView(qVar, i16);
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = this.f70520x;
        if (g1Var != null) {
            if (g1Var.getParent() == null) {
                frameLayout.addView(this.f70520x);
            }
            if (frameLayout == this.f70520x.getParent() && frameLayout.indexOfChild(this.f70520x) != frameLayout.getChildCount() - 1) {
                frameLayout.bringChildToFront(this.f70520x);
            }
        }
        getActiveRuntime().j(4, 1, this.f70522z);
    }
}
