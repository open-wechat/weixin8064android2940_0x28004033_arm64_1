package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/task/s1;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
public final class s1 implements com.tencent.mm.ipcinvoker.i<IPCVoid, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCVoid iPCVoid = IPCVoid.f64407d;
        try {
            AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent.f70529g.a(true);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_release_preloaded_instances_on_wx_bg, 0) == 1) {
                je.c cVar = new je.c(r1.f83975d, v0.values().length - 1);
                for (v0 v0Var : v0.values()) {
                    if (v0.NIL != v0Var) {
                        ((e65.q) q.p(v0Var)).b(new q1(cVar));
                    }
                }
                if (rVar == null) {
                }
            }
        } finally {
            if (rVar != null) {
                rVar.a(iPCVoid);
            }
        }
    }
}
