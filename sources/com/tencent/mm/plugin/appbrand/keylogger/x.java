package com.tencent.mm.plugin.appbrand.keylogger;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final Map f79335a = new ConcurrentHashMap();

    public long a(String str, String str2, y81.a aVar) {
        Long l16;
        String str3 = String.format("%s#%s#%s", str, str2, ((y81.h) aVar).f432836b);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f79335a;
        if (!concurrentHashMap.containsKey(str3) || (l16 = (Long) concurrentHashMap.get(str3)) == null) {
            return -1L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l16.longValue();
        concurrentHashMap.remove(str3);
        return jCurrentTimeMillis;
    }
}
