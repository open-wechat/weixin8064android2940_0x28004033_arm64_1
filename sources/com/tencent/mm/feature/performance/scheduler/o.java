package com.tencent.mm.feature.performance.scheduler;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public final class o extends wg.f {

    /* renamed from: b */
    public final /* synthetic */ q f63759b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar) {
        super(true);
        this.f63759b = qVar;
    }

    @Override // wg.f, wg.g
    public boolean d(wg.c batteryState, boolean z16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        String str = z16 ? "android.intent.action.ACTION_POWER_CONNECTED" : "android.intent.action.ACTION_POWER_DISCONNECTED";
        q qVar = this.f63759b;
        ArrayList arrayList = r.f63763g;
        qVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Long lValueOf = Long.valueOf(((r) next).f63765d);
            Object arrayList2 = linkedHashMap.get(lValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList2);
            }
            ((List) arrayList2).add(next);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            for (r rVar : (Iterable) entry.getValue()) {
                de5.c cVar = rVar.f63767f;
                if (cVar != null) {
                    cVar.cancel(true);
                }
                u0 u0Var = t0.f344539d;
                p pVar = new p(rVar, z16, str);
                long jLongValue = z16 ? ((Number) entry.getKey()).longValue() : 0L;
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                rVar.f63767f = t0Var.w(pVar, jLongValue, null);
            }
        }
        d.a(str);
        return !this.f391855a;
    }
}
