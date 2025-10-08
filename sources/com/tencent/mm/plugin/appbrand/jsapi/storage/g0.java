package com.tencent.mm.plugin.appbrand.jsapi.storage;

import com.tencent.mm.plugin.appbrand.appstorage.x1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import h21.o0;

/* loaded from: classes8.dex */
public class g0 implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78486d;

    /* renamed from: e */
    public final /* synthetic */ String f78487e;

    /* renamed from: f */
    public final /* synthetic */ int f78488f;

    /* renamed from: g */
    public final /* synthetic */ String f78489g;

    /* renamed from: h */
    public final /* synthetic */ String f78490h;

    /* renamed from: i */
    public final /* synthetic */ String f78491i;

    /* renamed from: m */
    public final /* synthetic */ i0 f78492m;

    /* renamed from: n */
    public final /* synthetic */ int f78493n;

    /* renamed from: o */
    public final /* synthetic */ long f78494o;

    /* renamed from: p */
    public final /* synthetic */ j0 f78495p;

    public g0(j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16, String str2, String str3, String str4, i0 i0Var, int i17, long j16) {
        this.f78495p = j0Var;
        this.f78486d = lVar;
        this.f78487e = str;
        this.f78488f = i16;
        this.f78489g = str2;
        this.f78490h = str3;
        this.f78491i = str4;
        this.f78492m = i0Var;
        this.f78493n = i17;
        this.f78494o = j16;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "JsApiSetStorage";
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f78486d;
        o0 o0Var = (o0) lVar.b(o0.class);
        vd.a aVar = (vd.a) uc.f.a(vd.a.class);
        String strD = m0.d(((com.tencent.mm.plugin.appbrand.luggage.customize.b) aVar).b(this.f78487e, o0Var.f258278s, o0Var.f258280u).l(this.f78488f, this.f78487e, this.f78489g, this.f78490h, this.f78491i));
        i0 i0Var = this.f78492m;
        if (i0Var != null) {
            lVar.a(this.f78493n, ((f0) i0Var).f78483a.o(strD));
        }
        int iB = z1.b(this.f78489g, this.f78490h);
        this.f78495p.getClass();
        x1.a(2, 1, iB, 1, System.currentTimeMillis() - this.f78494o, o0Var);
    }
}
