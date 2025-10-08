package rg;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class q3 {

    /* renamed from: a */
    public static final q3 f345378a = new q3();

    /* renamed from: b */
    public static final oh5.g f345379b = oh5.h.b(oh5.i.f319903d, p3.f345369d);

    public final Map a() {
        String str;
        String str2;
        com.tencent.matrix.batterycanary.monitor.feature.c cVar = (com.tencent.matrix.batterycanary.monitor.feature.c) wg.a.a(com.tencent.matrix.batterycanary.monitor.feature.c.class);
        if (cVar == null) {
            return ph5.q0.f327432d;
        }
        List<JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot> list = cVar.k(true).f33975h.f436550a;
        kotlin.jvm.internal.o.f(list, "getList(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot threadJiffiesSnapshot : list) {
            q3 q3Var = f345378a;
            String name = threadJiffiesSnapshot.f33979c;
            kotlin.jvm.internal.o.f(name, "name");
            int i16 = threadJiffiesSnapshot.f33978b;
            String strB = q3Var.b(name, i16);
            arrayList.add(strB != null ? new f3(strB, i16) : new f3(name, i16));
        }
        e3 e3Var = e3.f345268a;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            String str3 = "Miss";
            if (!it.hasNext()) {
                break;
            }
            f3 f3Var = (f3) it.next();
            oh5.o oVarA = e3.f345268a.a(f3Var);
            if (oVarA != null && (str2 = (String) oVarA.f319915d) != null) {
                str3 = str2;
            }
            if (oVarA == null || (str = (String) oVarA.f319916e) == null) {
                str = "";
            }
            arrayList2.add(new oh5.l(str3, new oh5.l(f3Var, str)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            String str4 = (String) ((oh5.l) next).f319907d;
            Object arrayList3 = linkedHashMap.get(str4);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(str4, arrayList3);
            }
            ((List) arrayList3).add(next);
        }
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iC = ph5.b1.c(ph5.d0.q(setEntrySet, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC);
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(iterable, 10));
            Iterator it6 = iterable.iterator();
            while (it6.hasNext()) {
                arrayList4.add((oh5.l) ((oh5.l) it6.next()).f319908e);
            }
            linkedHashMap2.put(key, arrayList4);
        }
        List<Map.Entry> listD0 = ph5.n0.D0(linkedHashMap2.entrySet(), new d3(new c3("Bad", "Miss")));
        int iC2 = ph5.b1.c(ph5.d0.q(listD0, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iC2 >= 16 ? iC2 : 16);
        for (Map.Entry entry2 : listD0) {
            linkedHashMap3.put(entry2.getKey(), entry2.getValue());
        }
        int i17 = com.tencent.mm.feature.performance.api.a.f63578o0;
        return linkedHashMap3;
    }

    public final String b(String name, int i16) {
        boolean z16;
        kotlin.jvm.internal.o.g(name, "name");
        oh5.g gVar = f345379b;
        Iterator it = ((List) gVar.getValue()).iterator();
        String str = null;
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            o3 o3Var = (o3) it.next();
            String strA = o3Var.a(name, i16);
            if (strA != null) {
                z16 = o3Var instanceof n3;
                str = strA;
                break;
            }
            str = strA;
        }
        if (str == null || !z16) {
            return str;
        }
        Iterator it5 = ((List) gVar.getValue()).iterator();
        while (it5.hasNext()) {
            String strA2 = ((o3) it5.next()).a(str, i16);
            if (strA2 != null) {
                return strA2;
            }
        }
        return str;
    }
}
