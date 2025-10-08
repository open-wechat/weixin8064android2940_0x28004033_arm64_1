package com.tencent.mm.plugin.appbrand.app;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/ipcinvoker/type/IPCString;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/ipcinvoker/type/IPCString;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class n<InputType, ResultType> implements com.tencent.mm.ipcinvoker.i {

    /* renamed from: d, reason: collision with root package name */
    public static final n f70846d = new n();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        try {
            com.tencent.mm.plugin.appbrand.task.s0 s0VarA = com.tencent.mm.plugin.appbrand.task.s0.f83978h.a();
            LuggageServiceType luggageServiceType = LuggageServiceType.f29142e;
            String value = iPCString.f64406d;
            kotlin.jvm.internal.o.f(value, "value");
            s0VarA.O(luggageServiceType, com.tencent.mm.plugin.appbrand.service.r5.valueOf(value));
            if (rVar != null) {
                df0.a.a(rVar);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandMixExportLogicServiceAnyProcess", e16, "preloadEnvForMiniProgram", new Object[0]);
        }
    }
}
