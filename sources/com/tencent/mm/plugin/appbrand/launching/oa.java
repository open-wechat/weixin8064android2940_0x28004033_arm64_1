package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/oa;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/plugin/appbrand/launching/ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs;", "Lcom/tencent/mm/plugin/appbrand/launching/ModularizingPkgRetrieverContract$IPCCallResult;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class oa implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) throws ExecutionException, InterruptedException {
        ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs = (ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs) obj;
        if (modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs == null) {
            return null;
        }
        pa paVar = new pa();
        AtomicReference atomicReference = new AtomicReference(null);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        na naVar = new na(atomicBoolean, modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs, atomicReference);
        int i16 = ga.f79755a;
        ca caVar = ca.f79664a;
        u3 u3Var = u3.f80354a;
        String str = modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79592s;
        kotlin.jvm.internal.o.d(str);
        caVar.a(u3Var, modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs, ph5.b0.c(str), new ka(naVar), new la(naVar), new ma(naVar, modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs), paVar, null);
        Iterator it = paVar.f80013d.iterator();
        while (it.hasNext()) {
            ((de5.c) it.next()).get();
        }
        try {
            return (ModularizingPkgRetrieverContract$IPCCallResult) atomicReference.get();
        } finally {
            atomicBoolean.set(true);
        }
    }
}
