package com.tencent.mm.plugin.appbrand.app;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public class pa extends bv4.w implements j11.q0 {
    public com.tencent.mm.plugin.appbrand.appcache.b4 aa(String pkgKey, int i16, int i17, String str) {
        com.tencent.mm.plugin.appbrand.appcache.ba wxaPkgStorageRouter = ((PluginAppBrand) bv4.n0.c(PluginAppBrand.class)).getWxaPkgStorageRouter();
        wxaPkgStorageRouter.getClass();
        kotlin.jvm.internal.o.g(pkgKey, "pkgKey");
        return ((str == null || str.length() == 0) && !(wk5.i0.l(pkgKey, "$__PLUGINCODE__", false) && com.tencent.mm.plugin.appbrand.appcache.g0.a(i16))) ? wxaPkgStorageRouter.f71079a : wxaPkgStorageRouter.f71080b;
    }
}
