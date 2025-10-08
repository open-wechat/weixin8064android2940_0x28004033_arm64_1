package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class n3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f81058a;

    public n3(h3 h3Var) {
        this.f81058a = h3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ma5.g gVarI;
        h3 h3Var = this.f81058a;
        if (h3Var.f73819d) {
            h3Var.g("tryGetProcessPreloadedPageView EXPIRED return null", new Object[0]);
            gVarI = null;
        } else {
            h3Var.h("MicroMsg.AppBrand.AppBrandRuntimeBoostStrategy[preload]", "tryGetProcessPreloadedPageView, entered");
            String str = h3Var.f73817b.f70470m;
            gVarI = h3Var.i("tryGetProcessPreloadedPageView").i(new b4(h3Var));
            gVarI.K(new a4(h3Var, str));
        }
        if (gVarI != null) {
            e65.u.a(gVarI);
        }
        return null;
    }
}
