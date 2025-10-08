package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.platform.window.WxaWindowLayoutParams;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class j5 extends FrameLayout implements xb, nb1.g {

    /* renamed from: d, reason: collision with root package name */
    public final Context f74039d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f74040e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f74041f;

    /* renamed from: g, reason: collision with root package name */
    public final Class f74042g;

    /* renamed from: h, reason: collision with root package name */
    public final FrameLayout f74043h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.widget.input.g1 f74044i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f74045m;

    /* renamed from: n, reason: collision with root package name */
    public final Map f74046n;

    /* renamed from: o, reason: collision with root package name */
    public final ec f74047o;

    /* renamed from: p, reason: collision with root package name */
    public nb1.n f74048p;

    /* renamed from: q, reason: collision with root package name */
    public final i5 f74049q;

    public j5(Context context, Class cls) {
        super(context);
        this.f74040e = true;
        this.f74045m = new LinkedList();
        this.f74046n = new HashMap();
        this.f74043h = this;
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = new com.tencent.mm.plugin.appbrand.widget.input.g1(getContext(), this);
        this.f74044i = g1Var;
        addView(g1Var);
        this.f74047o = new f5(this);
        this.f74049q = new i5(this, 0, 0, 0, 0);
        this.f74039d = context;
        this.f74042g = cls;
    }

    @Override // nb1.g
    public void G1(WxaWindowLayoutParams wxaWindowLayoutParams, AppBrandRuntime appBrandRuntime) {
    }

    @Override // nb1.g
    public boolean H2() {
        return false;
    }

    public final void a(com.tencent.mm.plugin.appbrand.widget.q qVar) {
        FrameLayout frameLayout = this.f74043h;
        int childCount = frameLayout.getChildCount();
        int i16 = 0;
        com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = this.f74044i;
        if (g1Var != null) {
            int childCount2 = frameLayout.getChildCount();
            if (childCount2 > 1 || (childCount2 == 1 && g1Var != null)) {
                i16 = childCount - 1;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "loadNewRtContentView: name = [%s], index = [%d]", qVar.getTag(), Integer.valueOf(i16));
        frameLayout.addView(qVar, i16);
        frameLayout.setBackgroundColor(getResources().getColor(R.color.f35333d));
        t();
        getActiveRuntime().j(4, 1, this.f74047o);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this == ((nb1.g) obj) ? 0 : -1;
    }

    @Override // nb1.g, nb1.p
    public nb1.k createFullscreenHandler(nb1.i iVar) {
        return (nb1.k) com.tencent.mm.plugin.appbrand.utils.o1.a("Luggage.WXA.WindowFullscreenHandler.Dummy", nb1.k.class);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AppBrandRuntime activeRuntime;
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 4 || (activeRuntime = getActiveRuntime()) == null || activeRuntime.q0()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        activeRuntime.A0();
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public AppBrandRuntime getActiveRuntime() {
        return (AppBrandRuntime) this.f74045m.peek();
    }

    public final Activity getActivity() {
        return mt4.a.a(this.f74039d);
    }

    @Override // nb1.g
    public nb1.e getNavigationBar() {
        return null;
    }

    @Override // nb1.g, nb1.p
    public nb1.n getOrientationHandler() {
        if (this.f74048p == null) {
            this.f74048p = new ba(this);
        }
        return this.f74048p;
    }

    @Override // nb1.g
    public Rect getSafeAreaInsets() {
        return null;
    }

    @Override // nb1.p
    public float getScale() {
        return 1.0f;
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public int getStackSize() {
        return this.f74045m.size();
    }

    @Override // nb1.p
    public nb1.f getStatusBar() {
        return null;
    }

    @Override // nb1.g, nb1.p
    public DisplayMetrics getVDisplayMetrics() {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        i5 windowCompatInfo = getWindowCompatInfo();
        int width = getWidth();
        windowCompatInfo.getClass();
        displayMetrics2.widthPixels = width + 0 + 0;
        displayMetrics2.heightPixels = getHeight() + 0 + 0;
        return displayMetrics2;
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public nb1.g getWindowAndroid() {
        return this;
    }

    public i5 getWindowCompatInfo() {
        return this.f74049q;
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public AppBrandRuntime i(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime == null) {
            throw new NullPointerException("Null runtime");
        }
        ListIterator listIterator = this.f74045m.listIterator();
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

    @Override // nb1.g
    public ViewGroup.LayoutParams i3(AppBrandRuntime appBrandRuntime) {
        return null;
    }

    @Override // nb1.g
    public boolean isInMultiWindowMode() {
        return false;
    }

    @Override // nb1.p
    public boolean isLargeScreenWindow() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public void j(AppBrandRuntime appBrandRuntime, AppBrandInitConfig appBrandInitConfig) {
        if (appBrandInitConfig == null) {
            return;
        }
        s(new a5(this, appBrandRuntime, appBrandInitConfig));
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public void k(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime == null) {
            return;
        }
        this.f74045m.remove(appBrandRuntime);
        ((HashMap) this.f74046n).remove(appBrandRuntime.f70470m, appBrandRuntime);
        ViewParent parent = appBrandRuntime.f70478r.getParent();
        FrameLayout frameLayout = this.f74043h;
        if (parent == frameLayout) {
            frameLayout.removeView(appBrandRuntime.f70478r);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public boolean m(AppBrandRuntime appBrandRuntime) {
        return this.f74045m.contains(appBrandRuntime);
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public void n(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime == null) {
            return;
        }
        s(new d5(this, appBrandRuntime));
    }

    @Override // com.tencent.mm.plugin.appbrand.xb
    public void p(AppBrandRuntime appBrandRuntime, Object obj, Runnable runnable) {
    }

    public final void q() {
        Iterator it = this.f74045m.iterator();
        while (it.hasNext()) {
            AppBrandRuntime appBrandRuntime = (AppBrandRuntime) it.next();
            appBrandRuntime.f70478r.setVisibility(8);
            ((HashMap) this.f74046n).put(appBrandRuntime.f70470m, appBrandRuntime);
            appBrandRuntime.E0();
        }
        this.f74045m.clear();
    }

    @Override // nb1.g
    public void q6(int i16, AppBrandRuntime appBrandRuntime) {
    }

    public void r(AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2, AppBrandInitConfig appBrandInitConfig) {
        if (!this.f74045m.contains(appBrandRuntime2)) {
            this.f74045m.push(appBrandRuntime2);
            if (this.f74043h.indexOfChild(appBrandRuntime2.f70478r) == -1) {
                a(appBrandRuntime2.f70478r);
            }
            ((HashMap) this.f74046n).remove(appBrandRuntime2.f70470m);
        }
        LinkedList linkedList = this.f74045m;
        linkedList.remove(appBrandRuntime2);
        linkedList.push(appBrandRuntime2);
        appBrandRuntime2.f70478r.setVisibility(0);
        FrameLayout frameLayout = this.f74043h;
        com.tencent.mm.plugin.appbrand.widget.q qVar = appBrandRuntime2.f70478r;
        if (frameLayout.indexOfChild(qVar) == -1) {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "bringRtViewToTop: such runtime view does not exist", null);
        } else {
            frameLayout.bringChildToFront(qVar);
            com.tencent.mm.plugin.appbrand.widget.input.g1 g1Var = this.f74044i;
            if (g1Var != null) {
                frameLayout.bringChildToFront(g1Var);
            }
            t();
            this.f74043h.setBackgroundColor(getResources().getColor(R.color.f35333d));
        }
        appBrandRuntime2.K();
        appBrandRuntime2.f70471n = appBrandRuntime;
        appBrandRuntime2.H(appBrandInitConfig);
        if (appBrandRuntime != null) {
            appBrandRuntime.I();
            appBrandRuntime2.L();
        }
    }

    public final void s(Runnable runnable) {
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    @Override // nb1.g, nb1.p
    public void setSoftOrientation(String str) {
    }

    @Override // nb1.g
    public void setWindowDescription(nb1.d dVar) {
    }

    @Override // nb1.g, nb1.p
    public boolean shouldInLargeScreenCompatMode() {
        return false;
    }

    public final void t() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            com.tencent.mm.sdk.platformtools.x3.h(new e5(this));
            return;
        }
        FrameLayout frameLayout = this.f74043h;
        this.f74049q.getClass();
        frameLayout.setPadding(0, 0, 0, 0);
    }
}
