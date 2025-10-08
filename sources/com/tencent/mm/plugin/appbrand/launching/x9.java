package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import wq4.u20;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/x9;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/plugin/appbrand/launching/ModularizingPkgBatchLoadTransaction$IPCCallArgs;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class x9 implements com.tencent.mm.ipcinvoker.i<ModularizingPkgBatchLoadTransaction$IPCCallArgs, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        ModularizingPkgBatchLoadTransaction$IPCCallArgs modularizingPkgBatchLoadTransaction$IPCCallArgs = (ModularizingPkgBatchLoadTransaction$IPCCallArgs) obj;
        if (modularizingPkgBatchLoadTransaction$IPCCallArgs != null) {
            try {
                List<ModularizingPkgBatchLoadTransaction$IPCCallModuleItem> list = modularizingPkgBatchLoadTransaction$IPCCallArgs.f79570s;
                int i16 = 1;
                if (!(list == null || list.isEmpty())) {
                    ts4.a aVar = new ts4.a(list.size(), new w9(modularizingPkgBatchLoadTransaction$IPCCallArgs));
                    pa paVar = new pa();
                    u20 u20Var = new u20();
                    u20Var.f411237d = modularizingPkgBatchLoadTransaction$IPCCallArgs.f79589p.f83046h;
                    u20Var.f411238e = modularizingPkgBatchLoadTransaction$IPCCallArgs.f79590q;
                    if (!modularizingPkgBatchLoadTransaction$IPCCallArgs.f79591r) {
                        i16 = 101;
                    }
                    u20Var.f411239f = i16;
                    p9 p9Var = new p9(u20Var, modularizingPkgBatchLoadTransaction$IPCCallArgs.f79571t);
                    for (ModularizingPkgBatchLoadTransaction$IPCCallModuleItem modularizingPkgBatchLoadTransaction$IPCCallModuleItem : list) {
                        String str = modularizingPkgBatchLoadTransaction$IPCCallModuleItem.f79572d;
                        com.tencent.luggage.sdk.launching.h hVar = modularizingPkgBatchLoadTransaction$IPCCallModuleItem.f79573e;
                        int i17 = ga.f79755a;
                        ca.f79664a.a(u3.f80354a, modularizingPkgBatchLoadTransaction$IPCCallArgs, ph5.b0.c(str), new t9(hVar, aVar), new u9(hVar), new v9(hVar, modularizingPkgBatchLoadTransaction$IPCCallArgs, aVar), paVar, p9Var);
                    }
                    Iterator it = paVar.f80013d.iterator();
                    while (it.hasNext()) {
                        ((de5.c) it.next()).get();
                    }
                    p9Var.b();
                } else if (rVar == null) {
                }
            } finally {
                if (rVar != null) {
                    df0.a.a(rVar);
                }
            }
        } else if (rVar == null) {
        }
    }
}
