package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class x8 implements fk.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t8 f86880a;

    public x8(t8 t8Var) {
        this.f86880a = t8Var;
    }

    @Override // fk.j1
    public void a(String str, fk.k1 k1Var) {
        boolean z16 = Boolean.parseBoolean(str);
        t8 t8Var = this.f86880a;
        if (z16) {
            z8 z8Var = t8Var.f83772J;
            z8Var.f86934b = k1Var.f230023a;
            z8Var.f86935c = k1Var.f230024b;
            z8Var.f86936d = k1Var;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        Integer numValueOf = Integer.valueOf(t8Var.hashCode());
        z8 z8Var2 = t8Var.f83772J;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "notifyWxConfigReadyIfNeed end by AddonV8, applied=%b, hash=%d, reportWxConfigInjectEnd cost=%dms", boolValueOf, numValueOf, Long.valueOf(z8Var2.f86935c - z8Var2.f86934b));
        t8 t8Var2 = this.f86880a;
        z8 z8Var3 = t8Var2.f83772J;
        t8Var2.E0(z8Var3.f86933a, z8Var3.f86934b, z8Var3.f86935c, z8Var3.f86936d);
    }
}
