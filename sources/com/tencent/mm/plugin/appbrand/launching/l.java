package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/l;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/plugin/appbrand/launching/AppBrandCgiPrefetchApi$GetPrefetchResultReq;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class l implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        v vVarA;
        AppBrandCgiPrefetchApi$GetPrefetchResultReq appBrandCgiPrefetchApi$GetPrefetchResultReq = (AppBrandCgiPrefetchApi$GetPrefetchResultReq) obj;
        if (appBrandCgiPrefetchApi$GetPrefetchResultReq != null && (vVarA = u.f80345a.a(appBrandCgiPrefetchApi$GetPrefetchResultReq.f79460e, appBrandCgiPrefetchApi$GetPrefetchResultReq.f79459d, false)) != null) {
            return new IPCBoolean(vVarA.f80376f.isDone());
        }
        return new IPCBoolean(false);
    }
}
