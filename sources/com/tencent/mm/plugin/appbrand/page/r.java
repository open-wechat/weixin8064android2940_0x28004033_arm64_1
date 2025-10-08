package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.jsapi.webview.t$$a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class r extends com.tencent.mm.plugin.appbrand.y implements com.tencent.mm.plugin.appbrand.jsapi.a0 {

    /* renamed from: y */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.b0 f81956y = new com.tencent.mm.plugin.appbrand.jsapi.b0();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void A(com.tencent.mm.plugin.appbrand.jsapi.x xVar) {
        this.f81956y.A(xVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void f(com.tencent.mm.plugin.appbrand.jsapi.w wVar) {
        this.f81956y.f(wVar);
    }

    public void f0(com.tencent.mm.plugin.appbrand.jsapi.u uVar) {
        this.f81956y.f75354h.add(uVar);
    }

    public void g0(com.tencent.mm.plugin.appbrand.jsapi.y yVar) {
        this.f81956y.f75356m.add(yVar);
    }

    public void h0(com.tencent.mm.plugin.appbrand.jsapi.z zVar) {
        com.tencent.mm.plugin.appbrand.jsapi.b0 b0Var = this.f81956y;
        if (zVar == null) {
            b0Var.getClass();
        } else if (b0Var.f75359p.get()) {
            zVar.onReady();
        } else {
            b0Var.f75350d.add(zVar);
        }
    }

    public void i0(boolean z16) {
        this.f81956y.h(z16);
    }

    public boolean j0() {
        Iterator it = this.f81956y.f75354h.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            if (((t$$a) ((com.tencent.mm.plugin.appbrand.jsapi.u) it.next())).f78962a.u0()) {
                z16 = true;
            }
        }
        return z16;
    }

    public void k0() {
        Iterator it = this.f81956y.f75355i.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void l(com.tencent.mm.plugin.appbrand.jsapi.x xVar) {
        this.f81956y.l(xVar);
    }

    public void l0() {
        com.tencent.mm.plugin.appbrand.jsapi.b0 b0Var = this.f81956y;
        Iterator it = b0Var.f75351e.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.appbrand.jsapi.v) it.next()).c();
        }
        b0Var.h(false);
    }

    public void m0() {
        Iterator it = this.f81956y.f75353g.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.appbrand.jsapi.w) it.next()).onDestroy();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void n(com.tencent.mm.plugin.appbrand.jsapi.w wVar) {
        this.f81956y.n(wVar);
    }

    public void n0() {
        com.tencent.mm.plugin.appbrand.jsapi.b0 b0Var = this.f81956y;
        Iterator it = b0Var.f75352f.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.appbrand.jsapi.x) it.next()).b();
        }
        b0Var.h(true);
    }

    public void o0() {
        com.tencent.mm.plugin.appbrand.jsapi.b0 b0Var = this.f81956y;
        b0Var.f75359p.set(true);
        Iterator it = b0Var.f75350d.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.appbrand.jsapi.z) it.next()).onReady();
        }
    }

    public void p0() {
        ViewGroup viewGroup = ((p5) this).F;
        if (viewGroup == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewGroup, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandComponentViewWxa", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewGroup.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewGroup, "com/tencent/mm/plugin/appbrand/page/AppBrandComponentViewWxa", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void q0(Runnable runnable) {
        ViewGroup viewGroup;
        if (runnable == null || (viewGroup = ((p5) this).F) == null) {
            return;
        }
        viewGroup.post(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void r(com.tencent.mm.plugin.appbrand.jsapi.v vVar) {
        this.f81956y.r(vVar);
    }

    public void r0() {
        s0();
    }

    public void s0() {
        com.tencent.mm.plugin.appbrand.jsapi.b0 b0Var = this.f81956y;
        b0Var.f75350d.clear();
        b0Var.f75353g.clear();
        b0Var.f75351e.clear();
        b0Var.f75352f.clear();
        b0Var.f75354h.clear();
        b0Var.f75355i.clear();
        b0Var.f75357n.clear();
        b0Var.f75356m.clear();
    }

    public void t0(com.tencent.mm.plugin.appbrand.jsapi.y yVar) {
        this.f81956y.f75356m.remove(yVar);
    }

    public void u0(com.tencent.mm.plugin.appbrand.jsapi.z zVar) {
        this.f81956y.f75350d.remove(zVar);
    }

    public final void v0(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            runnable.run();
        } else {
            q0(runnable);
        }
    }

    public void w0() {
        ViewGroup viewGroup = ((p5) this).F;
        if (viewGroup == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewGroup, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandComponentViewWxa", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewGroup.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewGroup, "com/tencent/mm/plugin/appbrand/page/AppBrandComponentViewWxa", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void x(com.tencent.mm.plugin.appbrand.jsapi.v vVar) {
        this.f81956y.x(vVar);
    }
}
