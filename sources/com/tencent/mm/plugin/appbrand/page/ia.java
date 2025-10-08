package com.tencent.mm.plugin.appbrand.page;

import android.util.LongSparseArray;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class ia {

    /* renamed from: a, reason: collision with root package name */
    public final LongSparseArray f81662a = new LongSparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final LongSparseArray f81663b = new LongSparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final LongSparseArray f81664c = new LongSparseArray();

    public void a(long j16, String str, Object obj, boolean z16) {
        LongSparseArray longSparseArray = this.f81664c;
        Map map = (Map) longSparseArray.get(j16);
        if (map == null) {
            if (!z16) {
                return;
            }
            map = new HashMap();
            longSparseArray.put(j16, map);
        }
        if ("routeInitReadyTime".equals(str) && map.containsKey(str)) {
            return;
        }
        map.put(str, obj);
    }
}
