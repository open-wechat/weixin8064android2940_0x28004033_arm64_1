package com.tencent.mm.plugin.appbrand.launching;

import java.util.List;

/* loaded from: classes8.dex */
public final class xa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.k6 f80514d;

    public xa(com.tencent.mm.plugin.appbrand.k6 runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f80514d = runtime;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        bb bbVarA;
        List<ya> list;
        String str2 = this.f80514d.f70470m;
        n nVar = (n) this.f80514d.Z1.b();
        kotlin.jvm.internal.o.f(nVar, "getCgiPrefetch(...)");
        String str3 = this.f80514d.a0().f28808w;
        kotlin.jvm.internal.o.f(str3, "getWxaLaunchInstanceId(...)");
        AppBrandCgiPrefetchedResp appBrandCgiPrefetchedRespA = nVar.a(2, str3, -1L);
        if (appBrandCgiPrefetchedRespA == null || (str = appBrandCgiPrefetchedRespA.f79463d) == null || (bbVarA = bb.f79645b.a(str)) == null || (list = bbVarA.f79646a) == null) {
            return;
        }
        for (ya yaVar : list) {
            if (yaVar.f80545c == 1) {
                String str4 = yaVar.f80543a;
                kb1.p pVar = kb1.t.f288088d;
                if (!ym5.l.e(str2) && !ym5.l.e(str4)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandJsApiUserAuth", "presetUserAuthorized for appId:%s api:%s", str2, str4);
                    kb1.t.f288088d.d(str2, str4);
                }
            }
        }
    }
}
