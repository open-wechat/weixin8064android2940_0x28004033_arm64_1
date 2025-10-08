package com.tencent.mm.plugin.appbrand.widget.input;

import com.tencent.mm.plugin.appbrand.page.za;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class d1 implements com.tencent.mm.plugin.appbrand.jsapi.v, com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f86134d;

    public d1(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        this.f86134d = new WeakReference(p5Var);
        p5Var.x(this);
        p5Var.f(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86134d.get();
        if (p5Var != null) {
            q1.c(p5Var, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86134d.get();
        if (p5Var != null) {
            if (p5Var.getF139119d() instanceof w4) {
                ((w4) p5Var.getF139119d()).hideVKB();
            }
            q1.c(p5Var, null);
            zc1.k0.b(new o1(p5Var));
            m.f86280a.f(p5Var);
            p5Var.r(this);
            p5Var.n(this);
            za zaVar = p5Var.L;
            if (zaVar != null) {
                r.f86375b.a(zaVar);
            }
        }
    }
}
