package com.tencent.matrix.lifecycle.supervisor;

import com.tencent.matrix.lifecycle.StatefulOwner;
import com.tencent.matrix.lifecycle.supervisor.SupervisorService;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes11.dex */
public final class o0 {
    public o0(kotlin.jvm.internal.i iVar) {
    }

    public final SupervisorService.RemoteProcessLifecycleProxy a(ProcessToken token) {
        Object objPutIfAbsent;
        Object objPutIfAbsent2;
        kotlin.jvm.internal.o.g(token, "token");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) SupervisorService.RemoteProcessLifecycleProxy.processProxies$delegate.getValue();
        Object concurrentHashMap2 = concurrentHashMap.get(token);
        if (concurrentHashMap2 == null && (objPutIfAbsent2 = concurrentHashMap.putIfAbsent(token, (concurrentHashMap2 = new ConcurrentHashMap()))) != null) {
            concurrentHashMap2 = objPutIfAbsent2;
        }
        ConcurrentMap concurrentMap = (ConcurrentMap) concurrentHashMap2;
        String str = token.f34207g;
        Object remoteProcessLifecycleProxy = concurrentMap.get(str);
        if (remoteProcessLifecycleProxy == null && (objPutIfAbsent = concurrentMap.putIfAbsent(str, (remoteProcessLifecycleProxy = new SupervisorService.RemoteProcessLifecycleProxy(token)))) != null) {
            remoteProcessLifecycleProxy = objPutIfAbsent;
        }
        return (SupervisorService.RemoteProcessLifecycleProxy) remoteProcessLifecycleProxy;
    }

    public final boolean b(ProcessToken token) {
        kotlin.jvm.internal.o.g(token, "token");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) SupervisorService.RemoteProcessLifecycleProxy.processProxies$delegate.getValue()).remove(token);
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            c cVar = DispatcherStateOwner.Companion;
            String name = (String) entry.getKey();
            StatefulOwner source = (StatefulOwner) entry.getValue();
            cVar.getClass();
            kotlin.jvm.internal.o.g(name, "name");
            kotlin.jvm.internal.o.g(source, "source");
            DispatcherStateOwner dispatcherStateOwner = (DispatcherStateOwner) DispatcherStateOwner.dispatchOwners.get(name);
            if (dispatcherStateOwner != null) {
                dispatcherStateOwner.removeSourceOwner(source);
            }
        }
        return true;
    }
}
