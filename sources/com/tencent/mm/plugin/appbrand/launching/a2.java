package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f79608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f79609e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(w1 w1Var, com.tencent.mm.plugin.appbrand.k6 k6Var) {
        super(0);
        this.f79608d = w1Var;
        this.f79609e = k6Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f79608d.a();
        s1 s1Var = d2.f79673a;
        com.tencent.mm.plugin.appbrand.k6 key = this.f79609e;
        y1 y1Var = (y1) s1Var;
        y1Var.getClass();
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeLaunchConditionForCommLib", "task(" + this.f79608d.hashCode() + ") interrupted, appId=" + this.f79609e.f70470m, null);
        return oh5.f0.f319900a;
    }
}
