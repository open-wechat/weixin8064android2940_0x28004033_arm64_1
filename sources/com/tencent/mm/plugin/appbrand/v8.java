package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class v8 implements fk.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f85399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8 f85400b;

    public v8(t8 t8Var, String str) {
        this.f85400b = t8Var;
        this.f85399a = str;
    }

    @Override // fk.j1
    public void a(String str, fk.k1 k1Var) {
        Long lValueOf = Long.valueOf(k1Var.f230024b - k1Var.f230023a);
        t8 t8Var = this.f85400b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "injectConfig end by AddonV8, cost=%dms, hash=%d", lValueOf, Integer.valueOf(t8Var.hashCode()));
        z8 z8Var = new z8(null);
        t8Var.f83772J = z8Var;
        z8Var.f86933a = this.f85399a;
        z8Var.f86934b = k1Var.f230023a;
        z8Var.f86935c = k1Var.f230024b;
        z8Var.f86936d = k1Var;
    }
}
