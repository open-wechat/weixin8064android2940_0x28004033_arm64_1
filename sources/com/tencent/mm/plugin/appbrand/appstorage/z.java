package com.tencent.mm.plugin.appbrand.appstorage;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class z {
    public z(kotlin.jvm.internal.i iVar) {
    }

    public final f0 a(long j16) {
        Map map = f0.f71775i;
        synchronized (map) {
            if (!((LinkedHashMap) map).keySet().contains(Long.valueOf(j16))) {
                map.put(Long.valueOf(j16), new f0(j16, ""));
            }
        }
        Object obj = ((LinkedHashMap) map).get(Long.valueOf(j16));
        kotlin.jvm.internal.o.d(obj);
        return (f0) obj;
    }
}
