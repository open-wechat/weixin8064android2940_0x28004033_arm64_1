package cj5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f24363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(u0 u0Var) {
        super(1);
        this.f24363d = u0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        sj5.c cVar = (sj5.c) obj;
        kotlin.jvm.internal.o.d(cVar);
        Map values = this.f24363d.f24364b;
        kotlin.jvm.internal.o.g(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = values.entrySet().iterator();
        while (true) {
            boolean z16 = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            sj5.c packageName = (sj5.c) entry.getKey();
            if (!kotlin.jvm.internal.o.b(cVar, packageName)) {
                kotlin.jvm.internal.o.g(packageName, "packageName");
                if (!kotlin.jvm.internal.o.b(cVar.d() ? null : cVar.e(), packageName)) {
                    z16 = false;
                }
            }
            if (z16) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it5 = linkedHashMap.entrySet().iterator();
        if (it5.hasNext()) {
            next = it5.next();
            if (it5.hasNext()) {
                int length = sj5.f.a((sj5.c) ((Map.Entry) next).getKey(), cVar).b().length();
                do {
                    Object next2 = it5.next();
                    int length2 = sj5.f.a((sj5.c) ((Map.Entry) next2).getKey(), cVar).b().length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it5.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return entry2.getValue();
        }
        return null;
    }
}
