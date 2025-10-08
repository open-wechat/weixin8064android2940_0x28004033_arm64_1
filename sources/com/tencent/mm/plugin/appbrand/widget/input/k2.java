package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class k2 implements he1.a {

    /* renamed from: j */
    public static Integer f86255j;

    /* renamed from: b */
    public p5 f86257b;

    /* renamed from: g */
    public View f86262g;

    /* renamed from: h */
    public i2 f86263h;

    /* renamed from: a */
    public int f86256a = 1;

    /* renamed from: c */
    public int f86258c = 0;

    /* renamed from: d */
    public final int[] f86259d = new int[2];

    /* renamed from: e */
    public final Rect f86260e = new Rect();

    /* renamed from: f */
    public boolean f86261f = false;

    /* renamed from: i */
    public final LinkedHashSet f86264i = new LinkedHashSet();

    public static int c(Context context) {
        if (f86255j == null) {
            f86255j = Integer.valueOf(com.tencent.mm.sdk.platformtools.d2.g(context));
        }
        return f86255j.intValue();
    }

    public static boolean h(Context context, int i16) {
        if (i16 <= 0) {
            return false;
        }
        if (f86255j == null) {
            f86255j = Integer.valueOf(com.tencent.mm.sdk.platformtools.d2.g(context));
        }
        if (f86255j.intValue() == i16) {
            return false;
        }
        f86255j = Integer.valueOf(i16);
        return true;
    }

    public void a(j2 j2Var) {
        if (j2Var != null) {
            LinkedHashSet linkedHashSet = this.f86264i;
            if (linkedHashSet.contains(j2Var)) {
                return;
            }
            linkedHashSet.add(j2Var);
        }
    }

    public final int b() {
        int measuredHeight;
        View view = this.f86262g;
        if ((view == null ? null : view.getRootView()) == null) {
            return 0;
        }
        View view2 = this.f86262g;
        Rect rect = this.f86260e;
        if (view2 != null) {
            view2.getWindowVisibleDisplayFrame(rect);
            View view3 = this.f86262g;
            int[] iArr = this.f86259d;
            view3.getLocationInWindow(iArr);
            rect.top = iArr[1];
        }
        View view4 = this.f86262g;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.c(view4)) {
            measuredHeight = this.f86262g.getMeasuredHeight();
        } else {
            View view5 = this.f86262g;
            measuredHeight = (view5 == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : view5.getContext()).getResources().getDisplayMetrics().heightPixels;
        }
        return measuredHeight - rect.top;
    }

    public final void d(int i16) {
        if (this.f86258c == 0) {
            this.f86258c = i16;
        }
        int iB = b() - i16;
        if (iB <= 0) {
            return;
        }
        View view = this.f86262g;
        boolean zH = h(view == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : view.getContext(), iB);
        Iterator it = ((LinkedHashSet) this.f86264i.clone()).iterator();
        while (it.hasNext()) {
            j2 j2Var = (j2) it.next();
            if (j2Var.getHeight() != iB) {
                j2Var.d(iB);
            }
        }
        i2 i2Var = this.f86263h;
        if (i2Var == null) {
            return;
        }
        if (zH || i2Var.getHeight() != iB) {
            this.f86263h.d(iB);
        }
    }

    public void e(View view, boolean z16, int i16) {
        this.f86262g = view;
        if (1 != this.f86256a) {
            return;
        }
        if (this.f86258c == 0) {
            this.f86258c = i16;
        }
        d(b() - i16);
        k(z16);
        this.f86258c = i16;
        this.f86262g = null;
    }

    public void f(View view, boolean z16, int i16, int i17, int i18, int i19) {
        this.f86262g = view;
        if (1 != this.f86256a) {
            return;
        }
        Rect rect = this.f86260e;
        if (view != null) {
            view.getWindowVisibleDisplayFrame(rect);
            View view2 = this.f86262g;
            int[] iArr = this.f86259d;
            view2.getLocationInWindow(iArr);
            rect.top = iArr[1];
        }
        int iHeight = rect.height();
        d(iHeight);
        k(b() > iHeight);
        this.f86258c = iHeight;
        this.f86262g = null;
    }

    public void g(j2 j2Var) {
        if (j2Var != null) {
            this.f86264i.remove(j2Var);
        }
    }

    public void i(int i16) {
        this.f86256a = i16;
        if (i16 == 1) {
            p5 p5Var = this.f86257b;
            if (p5Var != null) {
                p5Var.b();
                p5 p5Var2 = this.f86257b;
                if (p5Var2.f86360g != null) {
                    ComponentCallbacks2 componentCallbacks2 = p5Var2.f86359f;
                    if (componentCallbacks2 instanceof androidx.lifecycle.y) {
                        ((androidx.lifecycle.y) componentCallbacks2).getLifecycle().c(p5Var2.f86360g);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 2) {
            return;
        }
        final p5 p5Var3 = this.f86257b;
        if (p5Var3 == null) {
            this.f86256a = 1;
            return;
        }
        ComponentCallbacks2 componentCallbacks22 = p5Var3.f86359f;
        if (componentCallbacks22 instanceof androidx.lifecycle.y) {
            androidx.lifecycle.o lifecycle = ((androidx.lifecycle.y) componentCallbacks22).getLifecycle();
            androidx.lifecycle.x xVar = new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.appbrand.widget.input.KeyboardHeightProvider$3
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
                public void onPaused() {
                    p5Var3.b();
                }

                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
                public void onResumed() {
                    p5Var3.d();
                }
            };
            p5Var3.f86360g = xVar;
            lifecycle.a(xVar);
        }
        this.f86257b.d();
    }

    public final void j(h2 h2Var) {
        Iterator it = ((LinkedHashSet) this.f86264i.clone()).iterator();
        while (it.hasNext()) {
            h2Var.a((j2) it.next());
        }
    }

    public final void k(boolean z16) {
        if (this.f86261f != z16) {
            i2 i2Var = this.f86263h;
            if (i2Var != null) {
                i2Var.a(z16);
            }
            Iterator it = ((LinkedHashSet) this.f86264i.clone()).iterator();
            while (it.hasNext()) {
                ((j2) it.next()).a(z16);
            }
        }
        this.f86261f = z16;
    }
}
