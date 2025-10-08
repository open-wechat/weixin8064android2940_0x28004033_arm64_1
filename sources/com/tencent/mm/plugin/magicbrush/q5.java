package com.tencent.mm.plugin.magicbrush;

import com.tencent.mm.plugin.magicbrush.api.IMBNetworkService$Key;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

@cv4.b
/* loaded from: classes8.dex */
public final class q5 extends bv4.w implements y3 {
    public j23.r aa(String bizName, IMBNetworkService$Key type) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(type, "type");
        int i16 = p5.f139366a[type.ordinal()];
        if (i16 == 1) {
            AtomicInteger atomicInteger = t33.q.f360618a;
            HashMap map = t33.q.f360620c;
            if (map.containsKey(bizName)) {
                return (j23.r) map.get(bizName);
            }
            return null;
        }
        if (i16 != 2) {
            return null;
        }
        AtomicInteger atomicInteger2 = t33.q.f360618a;
        HashMap map2 = t33.q.f360621d;
        if (map2.containsKey(bizName)) {
            return (j23.r) map2.get(bizName);
        }
        return null;
    }

    public j23.r da(String bizName, IMBNetworkService$Key type) {
        j23.r pVar;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(type, "type");
        int i16 = p5.f139366a[type.ordinal()];
        if (i16 == 1) {
            AtomicInteger atomicInteger = t33.q.f360618a;
            HashMap map = t33.q.f360620c;
            if (map.containsKey(bizName)) {
                pVar = (t33.p) map.get(bizName);
                if (pVar == null) {
                    map.remove(bizName);
                    pVar = new t33.p(bizName);
                    map.put(bizName, pVar);
                }
            } else {
                pVar = new t33.p(bizName);
                map.put(bizName, pVar);
            }
        } else {
            if (i16 != 2) {
                return null;
            }
            AtomicInteger atomicInteger2 = t33.q.f360618a;
            HashMap map2 = t33.q.f360621d;
            if (map2.containsKey(bizName)) {
                pVar = (t33.m) map2.get(bizName);
                if (pVar == null) {
                    map2.remove(bizName);
                    pVar = new t33.m(bizName);
                    map2.put(bizName, pVar);
                }
            } else {
                pVar = new t33.m(bizName);
                map2.put(bizName, pVar);
            }
        }
        return pVar;
    }

    public String fa(IMBNetworkService$Key type) {
        kotlin.jvm.internal.o.g(type, "type");
        int i16 = p5.f139366a[type.ordinal()];
        if (i16 == 1) {
            AtomicInteger atomicInteger = t33.q.f360618a;
            return String.valueOf(t33.q.f360618a.incrementAndGet());
        }
        if (i16 != 2) {
            return null;
        }
        AtomicInteger atomicInteger2 = t33.q.f360618a;
        return String.valueOf(t33.q.f360619b.incrementAndGet());
    }
}
