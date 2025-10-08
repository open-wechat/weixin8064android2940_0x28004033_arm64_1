package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public final class ba extends da1.p {
    @Override // da1.p
    public void a(String transactionKey) {
        aa aaVar;
        kotlin.jvm.internal.o.g(transactionKey, "transactionKey");
        Map map = aa.f79621d;
        Map map2 = aa.f79621d;
        if (map2 instanceof ConcurrentHashMap) {
            aaVar = (aa) ((ConcurrentHashMap) map2).remove(transactionKey);
        } else {
            synchronized (map2) {
                aaVar = (aa) ((ConcurrentHashMap) map2).remove(transactionKey);
            }
        }
        if (aaVar != null) {
            ConcurrentLinkedQueue concurrentLinkedQueue = aaVar.f79623b;
            if (concurrentLinkedQueue.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.ModularizingPkgBatchLoadTransaction", "commit for key:" + aaVar.f79622a + " but no requests", null);
                return;
            }
            ArrayList arrayList = new ArrayList(ph5.d0.q(concurrentLinkedQueue, 10));
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                ia iaVar = (ia) it.next();
                arrayList.add(new ModularizingPkgBatchLoadTransaction$IPCCallModuleItem(iaVar.f79801c, (com.tencent.luggage.sdk.launching.h) ((oh5.n) iaVar.f79804f).getValue()));
            }
            ((da1.m) da1.n.f209400c).execute(new z9(aaVar, arrayList));
        }
    }

    @Override // da1.p
    public da1.q b(AppBrandRuntime runtime, String requestModuleName, String str) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(requestModuleName, "requestModuleName");
        return !(str == null || str.length() == 0) ? new ia(runtime, requestModuleName, str) : new ra(runtime, requestModuleName);
    }
}
