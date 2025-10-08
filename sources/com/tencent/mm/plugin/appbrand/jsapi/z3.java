package com.tencent.mm.plugin.appbrand.jsapi;

import wq4.bg;
import wq4.cg;

/* loaded from: classes8.dex */
public final class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f79022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bg f79023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f79024f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f79025g;

    public z3(a4 a4Var, bg bgVar, di5.l lVar, di5.l lVar2) {
        this.f79022d = a4Var;
        this.f79023e = bgVar;
        this.f79024f = lVar;
        this.f79025g = lVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a4 a4Var = this.f79022d;
        e65.d dVarZ0 = a4Var.f74273d.z0("/cgi-bin/mmbiz-bin/wxaattr/batchwxaattrsync", a4Var.f74270a, this.f79023e, cg.class);
        final di5.l lVar = this.f79024f;
        ((e65.q) dVarZ0.b(new e65.f(lVar) { // from class: com.tencent.mm.plugin.appbrand.jsapi.g4

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ di5.l f76449a;

            {
                kotlin.jvm.internal.o.g(lVar, "function");
                this.f76449a = lVar;
            }

            @Override // e65.f
            public final /* synthetic */ void a(Object obj) {
                this.f76449a.invoke(obj);
            }
        })).p(new y3(this.f79025g));
    }
}
