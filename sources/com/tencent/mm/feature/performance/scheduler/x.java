package com.tencent.mm.feature.performance.scheduler;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public final class x {
    public x(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(x xVar, ArrayList arrayList, boolean z16, String str) {
        xVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            Long lValueOf = Long.valueOf(((y) obj).f63778e);
            Object arrayList2 = linkedHashMap.get(lValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            for (y yVar : (Iterable) entry.getValue()) {
                de5.c cVar = yVar.f63780g;
                if (cVar != null) {
                    cVar.cancel(true);
                }
                u0 u0Var = t0.f344539d;
                w wVar = new w(yVar, z16, str);
                long jLongValue = yVar.f63777d ^ z16 ? ((Number) entry.getKey()).longValue() : 0L;
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                yVar.f63780g = t0Var.w(wVar, jLongValue, null);
            }
        }
    }
}
