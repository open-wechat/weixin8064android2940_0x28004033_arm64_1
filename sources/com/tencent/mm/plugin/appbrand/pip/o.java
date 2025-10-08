package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.jsapi.media.u1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class o extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f82421d;

    public o(o0 o0Var) {
        this.f82421d = o0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        l61.o oVar;
        m2.j(this.f82421d.f82422a, "onDestroy", null);
        c cVar = this.f82421d.f82437p;
        if (cVar != null && (oVar = cVar.f82340h) != null) {
            oVar.release();
        }
        this.f82421d.f82425d.setPipPageLifeCycleListener(null);
        com.tencent.mm.plugin.appbrand.x0.e(this.f82421d.f82424c.f70470m, this);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) {
        m2.j(this.f82421d.f82422a, "onPause, type: " + w0Var, null);
        this.f82421d.D = true;
        o0 o0Var = this.f82421d;
        if (o0Var.f82440s) {
            m2.j(o0Var.f82422a, "pipVideo has stopped, skip", null);
            return;
        }
        if (o0Var.f82437p == null) {
            return;
        }
        if (o0Var.f82434m != null) {
            o0Var.a("onPause");
        }
        l61.o oVar = this.f82421d.f82437p.f82340h;
        if (oVar != null) {
            if (oVar.b()) {
                m2.j(this.f82421d.f82422a, "background play enabled, skip", null);
                return;
            }
            u1 u1VarG = oVar.g();
            m2.j(this.f82421d.f82422a, "onPause, autoPauseStrategy: %s", u1VarG);
            if (!u1VarG.a(this.f82421d.f82424c.g0(), w0Var)) {
                m2.j(this.f82421d.f82422a, "onPause, not need pause video play", null);
            } else {
                m2.j(this.f82421d.f82422a, "onPause, pause", null);
                oVar.pause();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        m2.j(this.f82421d.f82422a, "onResume", null);
        this.f82421d.D = false;
        o0 o0Var = this.f82421d;
        if (o0Var.f82440s) {
            m2.j(o0Var.f82422a, "pipVideo has stopped, skip", null);
            return;
        }
        if (o0Var.f82437p == null) {
            return;
        }
        if (o0Var.f82434m != null) {
            o0Var.f82447z.requestFocus();
        }
        l61.o oVar = this.f82421d.f82437p.f82340h;
        if (oVar != null) {
            if (oVar.b()) {
                m2.j(this.f82421d.f82422a, "background play enabled, skip", null);
            } else {
                m2.j(this.f82421d.f82422a, "onResume, start", null);
                oVar.start();
            }
        }
    }
}
