package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import wq4.js3;

/* loaded from: classes8.dex */
public final class p4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e65.b f75219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u4 f75220f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f75221g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f75222h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ js3 f75223i;

    public p4(com.tencent.mm.plugin.appbrand.y yVar, e65.b bVar, u4 u4Var, int i16, String str, js3 js3Var) {
        this.f75218d = yVar;
        this.f75219e = bVar;
        this.f75220f = u4Var;
        this.f75221g = i16;
        this.f75222h = str;
        this.f75223i = js3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nb1.g r0Var;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75218d;
        if (!yVar.isRunning()) {
            this.f75219e.a(s.f75259d);
            return;
        }
        o4 o4Var = new o4(this.f75221g, this.f75219e, this.f75218d, this.f75220f, this.f75222h);
        u4 u4Var = this.f75220f;
        Context contextC = u4Var.c(yVar);
        AppBrandRuntime runtime = yVar.getRuntime();
        if (runtime == null || (r0Var = runtime.k0()) == null) {
            r0Var = new com.tencent.mm.plugin.appbrand.platform.window.activity.r0();
        }
        wd1.o oVar = new wd1.o(contextC, r0Var, o4Var);
        js3 js3Var = this.f75223i;
        oVar.setAppBrandName(js3Var.f402662g);
        oVar.setRequestDesc(js3Var.f402661f.f412558e);
        oVar.setApplyWording(js3Var.f402668p);
        oVar.setNegativeButtonText(js3Var.f402666n);
        oVar.setPositiveButtonText(js3Var.f402667o);
        oVar.setIconUrl(js3Var.f402663h);
        oVar.setFunctionButtonText("");
        nb1.g gVarE0 = yVar.e0();
        boolean z16 = false;
        if (gVarE0 != null && gVarE0.isLargeScreenWindow()) {
            z16 = true;
        }
        if (z16) {
            oVar.g(1);
        }
        if (kotlin.jvm.internal.o.b("scope.userInfo", js3Var.f402661f.f412557d)) {
            ie.i n4Var = (ie.i) bv4.n0.c(ie.i.class);
            if (n4Var == null) {
                n4Var = new n4(js3Var);
            }
            u4Var.e(u4Var.c(yVar), null, n4Var.zg(), "scope.userInfo", oVar);
            n4Var.y1(new l4(u4Var, yVar, n4Var, oVar));
        } else {
            String Scope = js3Var.f402661f.f412557d;
            kotlin.jvm.internal.o.f(Scope, "Scope");
            oVar.f390717z = Scope;
        }
        wd1.g2 dialogContainer = yVar.getDialogContainer();
        kotlin.jvm.internal.o.d(dialogContainer);
        dialogContainer.b(oVar);
    }
}
