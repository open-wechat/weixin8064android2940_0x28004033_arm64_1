package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/k;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/plugin/appbrand/launching/AppBrandCgiPrefetchApi$GetPrefetchResultReq;", "Lcom/tencent/mm/plugin/appbrand/launching/AppBrandCgiPrefetchedResp;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class k implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AppBrandCgiPrefetchApi$GetPrefetchResultReq appBrandCgiPrefetchApi$GetPrefetchResultReq = (AppBrandCgiPrefetchApi$GetPrefetchResultReq) obj;
        if (appBrandCgiPrefetchApi$GetPrefetchResultReq == null) {
            return null;
        }
        u uVar = u.f80345a;
        boolean z16 = appBrandCgiPrefetchApi$GetPrefetchResultReq.f79461f;
        int i16 = appBrandCgiPrefetchApi$GetPrefetchResultReq.f79460e;
        String str = appBrandCgiPrefetchApi$GetPrefetchResultReq.f79459d;
        v vVarA = uVar.a(i16, str, z16);
        if (vVarA == null) {
            return null;
        }
        try {
            long j16 = appBrandCgiPrefetchApi$GetPrefetchResultReq.f79462g;
            de5.c cVar = vVarA.f80376f;
            return j16 > 0 ? (AppBrandCgiPrefetchedResp) cVar.get(j16, TimeUnit.MILLISECONDS) : (AppBrandCgiPrefetchedResp) cVar.get();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCgiPrefetchBeforeLaunch", "GetResultTask(instanceId:" + str + ", type:" + i16 + ") await failed " + e16, null);
            return null;
        }
    }
}
