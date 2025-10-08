package com.tencent.mm.plugin.appbrand.page;

import android.content.res.Configuration;
import android.view.ViewGroup;
import java.lang.reflect.Proxy;

/* loaded from: classes8.dex */
public class tc implements db1.j, db1.c {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f82024a;

    /* renamed from: b, reason: collision with root package name */
    public final fb1.e f82025b;

    public tc(p5 page) {
        fb1.e aVar;
        kotlin.jvm.internal.o.g(page, "page");
        if (page.Y.getStatusBar() == null) {
            aVar = (fb1.e) Proxy.newProxyInstance(fb1.e.class.getClassLoader(), new Class[]{fb1.e.class}, new fb1.c());
        } else {
            ((ud.a) page.b(ud.a.class)).getClass();
            aVar = new fb1.a(page);
        }
        kotlin.jvm.internal.o.f(aVar, "createHelper(...)");
        this.f82024a = page;
        this.f82025b = aVar;
    }

    @Override // db1.j
    public void a() {
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            this.f82025b.a();
            return;
        }
        ViewGroup viewGroup = this.f82024a.F;
        if (viewGroup != null) {
            viewGroup.post(new qc(this));
        }
    }

    @Override // db1.c
    public void b() {
        fb1.e eVar = this.f82025b;
        eVar.c();
        fb1.a aVar = eVar instanceof fb1.a ? (fb1.a) eVar : null;
        if (aVar != null) {
            p5 p5Var = this.f82024a;
            aVar.e(p5Var.Y.shouldInLargeScreenCompatMode(), p5Var.getContext().getResources().getConfiguration().orientation);
        }
    }

    @Override // db1.c
    public void c() {
        this.f82025b.b();
    }

    @Override // db1.j
    public void d() {
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            this.f82025b.d();
            return;
        }
        ViewGroup viewGroup = this.f82024a.F;
        if (viewGroup != null) {
            viewGroup.post(new sc(this));
        }
    }

    @Override // db1.j
    public boolean e() {
        return this.f82025b.getCurrentState() == fb1.d.HIDDEN;
    }

    @Override // db1.c
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        fb1.e eVar = this.f82025b;
        fb1.a aVar = eVar instanceof fb1.a ? (fb1.a) eVar : null;
        if (aVar != null) {
            this.f82024a.q0(new rc(aVar, this, newConfig));
        }
    }

    @Override // db1.c
    public void onDestroy() {
    }
}
