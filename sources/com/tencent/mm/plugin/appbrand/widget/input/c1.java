package com.tencent.mm.plugin.appbrand.widget.input;

import android.app.Activity;
import android.view.ViewGroup;
import java.lang.ref.Reference;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class c1 implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: r, reason: collision with root package name */
    public static final c1 f86115r = new w0();

    /* renamed from: s, reason: collision with root package name */
    public static final t0.b f86116s = new t0.b();

    /* renamed from: d, reason: collision with root package name */
    public final Map f86117d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.page.p5 f86118e;

    /* renamed from: f, reason: collision with root package name */
    public final int f86119f;

    /* renamed from: g, reason: collision with root package name */
    public int f86120g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f86121h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f86122i;

    /* renamed from: m, reason: collision with root package name */
    public int f86123m;

    /* renamed from: n, reason: collision with root package name */
    public final Queue f86124n;

    /* renamed from: o, reason: collision with root package name */
    public int f86125o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f86126p;

    /* renamed from: q, reason: collision with root package name */
    public final Runnable f86127q;

    public c1(w0 w0Var) {
        this.f86117d = new t0.b();
        this.f86120g = 0;
        this.f86121h = false;
        this.f86122i = true;
        this.f86123m = -1;
        this.f86124n = new LinkedList();
        this.f86125o = 0;
        this.f86126p = new x0(this);
        this.f86127q = new z0(this);
        this.f86118e = null;
        this.f86119f = 0;
    }

    public static c1 a(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        if (p5Var == null || !p5Var.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.m("MicroMsg.AppBrandInputPageOffsetHelper", " obtain with invalid page " + p5Var, new Object[0]);
            return f86115r;
        }
        t0.b bVar = f86116s;
        c1 c1Var = (c1) bVar.getOrDefault(p5Var, null);
        if (c1Var != null) {
            return c1Var;
        }
        c1 c1Var2 = new c1(p5Var);
        bVar.put(p5Var, c1Var2);
        return c1Var2;
    }

    public static c1 b(Reference reference) {
        return a(reference == null ? null : (com.tencent.mm.plugin.appbrand.page.p5) reference.get());
    }

    public void c(int i16) {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = this.f86118e;
        if (p5Var.isRunning()) {
            int i17 = this.f86123m;
            if (i16 != i17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandInputPageOffsetHelper", "requestScrollDown, skip last-ticket %d, pass-in-ticket %d", Integer.valueOf(i17), Integer.valueOf(i16));
                return;
            }
            this.f86121h = true;
            this.f86122i = true;
            p5Var.F.post(this.f86126p);
        }
    }

    public void d(int i16) {
        e(i16, true, false);
    }

    public final void e(int i16, boolean z16, boolean z17) {
        Queue queue = this.f86124n;
        if (!z17) {
            queue.offer(new b1(i16, z16));
        }
        if (queue.size() <= 1 || z17) {
            this.f86123m = i16;
            this.f86122i = z16;
            f(true);
        }
    }

    public final void f(boolean z16) {
        if (z16) {
            this.f86120g = 0;
            this.f86121h = false;
        }
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = this.f86118e;
        if (p5Var == null || !p5Var.isRunning()) {
            g();
            return;
        }
        if (this.f86121h) {
            this.f86120g = 0;
            g();
            return;
        }
        int i16 = this.f86120g;
        Runnable runnable = this.f86127q;
        if (i16 == 0) {
            ViewGroup viewGroup = p5Var.F;
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.a1.b(viewGroup);
            p5Var.F.post(runnable);
            return;
        }
        ViewGroup viewGroup2 = p5Var.F;
        WeakHashMap weakHashMap2 = g4.o1.f235921a;
        g4.a1.b(viewGroup2);
        p5Var.F.postOnAnimationDelayed(runnable, 100L);
    }

    public final void g() {
        Queue queue = this.f86124n;
        if (queue.isEmpty()) {
            return;
        }
        queue.poll();
        if (queue.isEmpty()) {
            return;
        }
        b1 b1Var = (b1) queue.peek();
        e(b1Var.f86102a, b1Var.f86103b, true);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = this.f86118e;
        p5Var.n(this);
        f86116s.remove(p5Var);
    }

    public c1(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        this.f86117d = new t0.b();
        int i16 = 0;
        this.f86120g = 0;
        this.f86121h = false;
        this.f86122i = true;
        this.f86123m = -1;
        this.f86124n = new LinkedList();
        this.f86125o = 0;
        this.f86126p = new x0(this);
        this.f86127q = new z0(this);
        this.f86118e = p5Var;
        p5Var.f(this);
        Activity activityL0 = p5Var.L0();
        if (s35.m.f351716g && activityL0 != null) {
            i16 = s35.m.b(activityL0).f351724e;
        }
        this.f86119f = i16;
    }
}
