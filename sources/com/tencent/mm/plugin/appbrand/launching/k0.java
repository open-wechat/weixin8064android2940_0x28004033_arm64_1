package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class k0 implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandPreInitTask f79845d;

    public k0(AppBrandPreInitTask appBrandPreInitTask) {
        this.f79845d = appBrandPreInitTask;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Boolean bool = (Boolean) obj2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreInitTask", "AppBrandTeenModeTempAuthMgr check callback appId:%s, canGoOn:%b", str, bool);
        AppBrandPreInitTask appBrandPreInitTask = this.f79845d;
        boolean zEquals = str.equals(appBrandPreInitTask.f79499q.f72848d);
        o0 o0Var = appBrandPreInitTask.f79491f;
        if (zEquals && bool.booleanValue()) {
            o0Var.a(appBrandPreInitTask.f79499q, appBrandPreInitTask.f79495m.f80024o);
        } else {
            o0Var.a(null, null);
        }
        appBrandPreInitTask.r();
        return null;
    }
}
