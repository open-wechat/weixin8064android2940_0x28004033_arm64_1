package com.tencent.mm.plugin.appbrand.app;

import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/app/n8;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/plugin/appbrand/app/ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class n8 implements com.tencent.mm.ipcinvoker.i<IPCString, ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        String str = iPCString != null ? iPCString.f64406d : null;
        if (str != null) {
            ((e65.q) ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).T1(str).b(new l8(rVar))).p(new m8(rVar));
        } else if (rVar != null) {
            rVar.a(new ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult(0, false, "invalid appId"));
        }
    }
}
