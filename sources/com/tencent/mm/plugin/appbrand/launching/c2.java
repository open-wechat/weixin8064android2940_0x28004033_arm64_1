package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f79652d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(com.tencent.mm.plugin.appbrand.k6 k6Var) {
        super(0);
        this.f79652d = k6Var;
    }

    @Override // di5.a
    public Object invoke() {
        w1 w1Var = new w1();
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.f79652d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeLaunchConditionForCommLib", "obtainTask create new instance(" + w1Var.hashCode() + ") with appId(" + k6Var.f70470m + ')', null);
        w1Var.b(new z1(k6Var));
        b2 b2Var = new b2(w1Var, k6Var);
        String str = k6Var.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        b2Var.invoke(kVar);
        k6Var.M.a(kVar);
        return w1Var;
    }
}
