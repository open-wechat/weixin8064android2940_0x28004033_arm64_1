package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WAAppTaskUpdateResultAfterVersionFallBackStruct;
import com.tencent.mm.autogen.mmdata.rpt.WAAppTaskVersionFallBackActionStruct;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public abstract class z8 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f80577a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f80578b = new ConcurrentHashMap();

    public static final void a(String instanceId, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        WAAppTaskVersionFallBackActionStruct wAAppTaskVersionFallBackActionStruct = (WAAppTaskVersionFallBackActionStruct) f80577a.remove(instanceId);
        if (wAAppTaskVersionFallBackActionStruct == null) {
            return;
        }
        WAAppTaskUpdateResultAfterVersionFallBackStruct wAAppTaskUpdateResultAfterVersionFallBackStruct = new WAAppTaskUpdateResultAfterVersionFallBackStruct();
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58957d = wAAppTaskUpdateResultAfterVersionFallBackStruct.b("Appid", wAAppTaskVersionFallBackActionStruct.f58969d, true);
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58958e = wAAppTaskUpdateResultAfterVersionFallBackStruct.b("Username", wAAppTaskVersionFallBackActionStruct.f58970e, true);
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58959f = wAAppTaskUpdateResultAfterVersionFallBackStruct.b("InstanceId", wAAppTaskVersionFallBackActionStruct.f58978m, true);
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58960g = wAAppTaskVersionFallBackActionStruct.f58971f;
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58961h = wAAppTaskVersionFallBackActionStruct.f58972g;
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58962i = wAAppTaskVersionFallBackActionStruct.f58973h;
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58963j = z16 ? 1L : 0L;
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58964k = j16;
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58965l = wAAppTaskVersionFallBackActionStruct.f58975j;
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58966m = wAAppTaskUpdateResultAfterVersionFallBackStruct.b("NetType", wAAppTaskVersionFallBackActionStruct.f58976k, true);
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58967n = wAAppTaskVersionFallBackActionStruct.f58977l;
        Integer num = (Integer) f80578b.remove(instanceId);
        if (num == null) {
            num = 10000;
        }
        wAAppTaskUpdateResultAfterVersionFallBackStruct.f58968o = num.intValue();
        wAAppTaskUpdateResultAfterVersionFallBackStruct.k();
    }

    public static final void b(String instanceId, int i16) {
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        f80578b.put(instanceId, Integer.valueOf(i16));
    }
}
