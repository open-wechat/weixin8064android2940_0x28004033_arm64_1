package com.tencent.mm.plugin.appbrand.jsapi.storage;

import h21.o0;

/* loaded from: classes8.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78479d;

    /* renamed from: e */
    public final /* synthetic */ int f78480e;

    /* renamed from: f */
    public final /* synthetic */ String f78481f;

    /* renamed from: g */
    public final /* synthetic */ b0 f78482g;

    public a0(b0 b0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str) {
        this.f78482g = b0Var;
        this.f78479d = lVar;
        this.f78480e = i16;
        this.f78481f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f78479d;
        o0 o0Var = (o0) lVar.b(o0.class);
        vd.a aVar = (vd.a) uc.f.a(vd.a.class);
        b0 b0Var = this.f78482g;
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) aVar).b(b0Var.C(lVar), o0Var.f258278s, o0Var.f258280u).o(this.f78480e, b0Var.C(lVar), this.f78481f);
    }
}
