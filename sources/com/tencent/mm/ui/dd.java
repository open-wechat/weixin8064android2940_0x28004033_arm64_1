package com.tencent.mm.ui;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class dd {
    public dd(kotlin.jvm.internal.i iVar) {
    }

    public final kd a(Object tag) {
        Object objPutIfAbsent;
        kotlin.jvm.internal.o.g(tag, "tag");
        ConcurrentHashMap concurrentHashMap = kd.f195873d;
        Object kdVar = concurrentHashMap.get(tag);
        if (kdVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(tag, (kdVar = new kd(null)))) != null) {
            kdVar = objPutIfAbsent;
        }
        return (kd) kdVar;
    }
}
