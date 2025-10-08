package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final /* synthetic */ class j6$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j6 f74055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f74056e;

    public /* synthetic */ j6$$a(j6 j6Var, k6 k6Var) {
        this.f74055d = j6Var;
        this.f74056e = k6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final j6 j6Var = this.f74055d;
        k6 k6Var = this.f74056e;
        j6Var.getClass();
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_wxaapp_restart_on_notify_lowest_version, 1) == 1;
        boolean z17 = k6Var.a0().Q1 != null && j6.f74050e.equals(k6Var.a0().Q1.f80273e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeUpdateRunnerForAttrAsyncUpdated", "notify exptOpen:%b, isRestartedBySameReason:%b, appId:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), k6Var.f70470m);
        if (z16 && !z17 && com.tencent.mm.plugin.appbrand.appcache.g0.b(k6Var.f70472o.f72851g)) {
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.j6$$b
                @Override // java.lang.Runnable
                public final void run() {
                    k6 k6Var2 = j6Var.f74053c;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeRestartHelper", "showRestartPromptForAttrAsyncUpdated appId:%s, isSplashing:%b", k6Var2.f70470m, Boolean.valueOf(k6Var2.f70482t));
                    ((wd1.c0) k6Var2.S()).b(new ve(k6Var2.f70463d, k6Var2));
                }
            });
        }
    }
}
