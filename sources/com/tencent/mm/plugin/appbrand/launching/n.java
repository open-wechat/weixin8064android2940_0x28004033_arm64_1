package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class n {
    public final AppBrandCgiPrefetchedResp a(int i16, String instanceId, long j16) {
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        AppBrandCgiPrefetchedResp appBrandCgiPrefetchedResp = (AppBrandCgiPrefetchedResp) com.tencent.mm.ipcinvoker.d0.f(com.tencent.mm.sdk.platformtools.a3.f181961b, new AppBrandCgiPrefetchApi$GetPrefetchResultReq(instanceId, i16, false, j16), k.class);
        StringBuilder sb6 = new StringBuilder("peekPrefetchCgiResult: type=");
        sb6.append(i16);
        sb6.append(" id=");
        sb6.append(instanceId);
        sb6.append(" timeout=");
        sb6.append(j16);
        sb6.append(" resp?=");
        sb6.append(appBrandCgiPrefetchedResp != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCgiPrefetchBeforeLaunch", sb6.toString(), null);
        return appBrandCgiPrefetchedResp;
    }

    public final AppBrandCgiPrefetchedResp b(int i16, String instanceId) {
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        AppBrandCgiPrefetchedResp appBrandCgiPrefetchedResp = (AppBrandCgiPrefetchedResp) com.tencent.mm.ipcinvoker.d0.f(com.tencent.mm.sdk.platformtools.a3.f181961b, new AppBrandCgiPrefetchApi$GetPrefetchResultReq(instanceId, i16, true, -1L), k.class);
        StringBuilder sb6 = new StringBuilder("pullPrefetchCgiResult: type=");
        sb6.append(i16);
        sb6.append(" id=");
        sb6.append(instanceId);
        sb6.append(" null?=");
        sb6.append(appBrandCgiPrefetchedResp == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCgiPrefetchBeforeLaunch", sb6.toString(), null);
        return appBrandCgiPrefetchedResp;
    }
}
