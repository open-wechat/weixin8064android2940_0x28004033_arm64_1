package cj5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ph5.q1;

/* loaded from: classes14.dex */
public abstract class g1 {

    /* renamed from: a, reason: collision with root package name */
    public static final c1 f24281a = new c1(null);

    /* renamed from: b, reason: collision with root package name */
    public static final List f24282b;

    /* renamed from: c, reason: collision with root package name */
    public static final List f24283c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f24284d;

    /* renamed from: e, reason: collision with root package name */
    public static final Map f24285e;

    /* renamed from: f, reason: collision with root package name */
    public static final Set f24286f;

    /* renamed from: g, reason: collision with root package name */
    public static final Set f24287g;

    /* renamed from: h, reason: collision with root package name */
    public static final b1 f24288h;

    /* renamed from: i, reason: collision with root package name */
    public static final Map f24289i;

    /* renamed from: j, reason: collision with root package name */
    public static final Map f24290j;

    /* renamed from: k, reason: collision with root package name */
    public static final List f24291k;

    /* renamed from: l, reason: collision with root package name */
    public static final Map f24292l;

    static {
        Set<String> setY0 = ph5.z.y0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(ph5.d0.q(setY0, 10));
        for (String str : setY0) {
            c1 c1Var = f24281a;
            String strH = bk5.e.BOOLEAN.h();
            kotlin.jvm.internal.o.f(strH, "getDesc(...)");
            arrayList.add(c1.a(c1Var, "java/util/Collection", str, "Ljava/util/Collection;", strH));
        }
        f24282b = arrayList;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((b1) it.next()).f24249e);
        }
        f24283c = arrayList2;
        List list = f24282b;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((b1) it5.next()).f24246b.h());
        }
        lj5.a1 a1Var = lj5.a1.f298408a;
        c1 c1Var2 = f24281a;
        String strG = a1Var.g("Collection");
        bk5.e eVar = bk5.e.BOOLEAN;
        String strH2 = eVar.h();
        kotlin.jvm.internal.o.f(strH2, "getDesc(...)");
        b1 b1VarA = c1.a(c1Var2, strG, "contains", "Ljava/lang/Object;", strH2);
        f1 f1Var = f1.f24276g;
        oh5.l lVar = new oh5.l(b1VarA, f1Var);
        String strG2 = a1Var.g("Collection");
        String strH3 = eVar.h();
        kotlin.jvm.internal.o.f(strH3, "getDesc(...)");
        oh5.l lVar2 = new oh5.l(c1.a(c1Var2, strG2, "remove", "Ljava/lang/Object;", strH3), f1Var);
        String strG3 = a1Var.g("Map");
        String strH4 = eVar.h();
        kotlin.jvm.internal.o.f(strH4, "getDesc(...)");
        oh5.l lVar3 = new oh5.l(c1.a(c1Var2, strG3, "containsKey", "Ljava/lang/Object;", strH4), f1Var);
        String strG4 = a1Var.g("Map");
        String strH5 = eVar.h();
        kotlin.jvm.internal.o.f(strH5, "getDesc(...)");
        oh5.l lVar4 = new oh5.l(c1.a(c1Var2, strG4, "containsValue", "Ljava/lang/Object;", strH5), f1Var);
        String strG5 = a1Var.g("Map");
        String strH6 = eVar.h();
        kotlin.jvm.internal.o.f(strH6, "getDesc(...)");
        oh5.l lVar5 = new oh5.l(c1.a(c1Var2, strG5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strH6), f1Var);
        oh5.l lVar6 = new oh5.l(c1.a(c1Var2, a1Var.g("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), f1.f24277h);
        b1 b1VarA2 = c1.a(c1Var2, a1Var.g("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        f1 f1Var2 = f1.f24274e;
        oh5.l lVar7 = new oh5.l(b1VarA2, f1Var2);
        oh5.l lVar8 = new oh5.l(c1.a(c1Var2, a1Var.g("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), f1Var2);
        String strG6 = a1Var.g("List");
        bk5.e eVar2 = bk5.e.INT;
        String strH7 = eVar2.h();
        kotlin.jvm.internal.o.f(strH7, "getDesc(...)");
        b1 b1VarA3 = c1.a(c1Var2, strG6, "indexOf", "Ljava/lang/Object;", strH7);
        f1 f1Var3 = f1.f24275f;
        oh5.l lVar9 = new oh5.l(b1VarA3, f1Var3);
        String strG7 = a1Var.g("List");
        String strH8 = eVar2.h();
        kotlin.jvm.internal.o.f(strH8, "getDesc(...)");
        Map mapJ = ph5.c1.j(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, new oh5.l(c1.a(c1Var2, strG7, "lastIndexOf", "Ljava/lang/Object;", strH8), f1Var3));
        f24284d = mapJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ph5.b1.c(mapJ.size()));
        for (Map.Entry entry : mapJ.entrySet()) {
            linkedHashMap.put(((b1) entry.getKey()).f24249e, entry.getValue());
        }
        f24285e = linkedHashMap;
        Set setG = q1.g(f24284d.keySet(), f24282b);
        ArrayList arrayList4 = new ArrayList(ph5.d0.q(setG, 10));
        Iterator it6 = setG.iterator();
        while (it6.hasNext()) {
            arrayList4.add(((b1) it6.next()).f24246b);
        }
        f24286f = ph5.n0.V0(arrayList4);
        ArrayList arrayList5 = new ArrayList(ph5.d0.q(setG, 10));
        Iterator it7 = setG.iterator();
        while (it7.hasNext()) {
            arrayList5.add(((b1) it7.next()).f24249e);
        }
        f24287g = ph5.n0.V0(arrayList5);
        c1 c1Var3 = f24281a;
        bk5.e eVar3 = bk5.e.INT;
        String strH9 = eVar3.h();
        kotlin.jvm.internal.o.f(strH9, "getDesc(...)");
        b1 b1VarA4 = c1.a(c1Var3, "java/util/List", "removeAt", strH9, "Ljava/lang/Object;");
        f24288h = b1VarA4;
        String strF = a1Var.f("Number");
        String strH10 = bk5.e.BYTE.h();
        kotlin.jvm.internal.o.f(strH10, "getDesc(...)");
        oh5.l lVar10 = new oh5.l(c1.a(c1Var3, strF, "toByte", "", strH10), sj5.g.k("byteValue"));
        String strF2 = a1Var.f("Number");
        String strH11 = bk5.e.SHORT.h();
        kotlin.jvm.internal.o.f(strH11, "getDesc(...)");
        oh5.l lVar11 = new oh5.l(c1.a(c1Var3, strF2, "toShort", "", strH11), sj5.g.k("shortValue"));
        String strF3 = a1Var.f("Number");
        String strH12 = eVar3.h();
        kotlin.jvm.internal.o.f(strH12, "getDesc(...)");
        oh5.l lVar12 = new oh5.l(c1.a(c1Var3, strF3, "toInt", "", strH12), sj5.g.k("intValue"));
        String strF4 = a1Var.f("Number");
        String strH13 = bk5.e.LONG.h();
        kotlin.jvm.internal.o.f(strH13, "getDesc(...)");
        oh5.l lVar13 = new oh5.l(c1.a(c1Var3, strF4, "toLong", "", strH13), sj5.g.k("longValue"));
        String strF5 = a1Var.f("Number");
        String strH14 = bk5.e.FLOAT.h();
        kotlin.jvm.internal.o.f(strH14, "getDesc(...)");
        oh5.l lVar14 = new oh5.l(c1.a(c1Var3, strF5, "toFloat", "", strH14), sj5.g.k("floatValue"));
        String strF6 = a1Var.f("Number");
        String strH15 = bk5.e.DOUBLE.h();
        kotlin.jvm.internal.o.f(strH15, "getDesc(...)");
        oh5.l lVar15 = new oh5.l(c1.a(c1Var3, strF6, "toDouble", "", strH15), sj5.g.k("doubleValue"));
        oh5.l lVar16 = new oh5.l(b1VarA4, sj5.g.k("remove"));
        String strF7 = a1Var.f("CharSequence");
        String strH16 = eVar3.h();
        kotlin.jvm.internal.o.f(strH16, "getDesc(...)");
        String strH17 = bk5.e.CHAR.h();
        kotlin.jvm.internal.o.f(strH17, "getDesc(...)");
        Map mapJ2 = ph5.c1.j(lVar10, lVar11, lVar12, lVar13, lVar14, lVar15, lVar16, new oh5.l(c1.a(c1Var3, strF7, "get", strH16, strH17), sj5.g.k("charAt")));
        f24289i = mapJ2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ph5.b1.c(mapJ2.size()));
        for (Map.Entry entry2 : mapJ2.entrySet()) {
            linkedHashMap2.put(((b1) entry2.getKey()).f24249e, entry2.getValue());
        }
        f24290j = linkedHashMap2;
        Map map = f24289i;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            b1 b1Var = (b1) entry3.getKey();
            sj5.g name = (sj5.g) entry3.getValue();
            String classInternalName = b1Var.f24245a;
            String parameters = b1Var.f24247c;
            String returnType = b1Var.f24248d;
            b1Var.getClass();
            kotlin.jvm.internal.o.g(classInternalName, "classInternalName");
            kotlin.jvm.internal.o.g(name, "name");
            kotlin.jvm.internal.o.g(parameters, "parameters");
            kotlin.jvm.internal.o.g(returnType, "returnType");
            String jvmDescriptor = name + '(' + parameters + ')' + returnType;
            kotlin.jvm.internal.o.g(jvmDescriptor, "jvmDescriptor");
            linkedHashSet.add(classInternalName + '.' + jvmDescriptor);
        }
        Set setKeySet = f24289i.keySet();
        ArrayList arrayList6 = new ArrayList(ph5.d0.q(setKeySet, 10));
        Iterator it8 = setKeySet.iterator();
        while (it8.hasNext()) {
            arrayList6.add(((b1) it8.next()).f24246b);
        }
        f24291k = arrayList6;
        Set<Map.Entry> setEntrySet = f24289i.entrySet();
        ArrayList<oh5.l> arrayList7 = new ArrayList(ph5.d0.q(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new oh5.l(((b1) entry4.getKey()).f24246b, entry4.getValue()));
        }
        int iC = ph5.b1.c(ph5.d0.q(arrayList7, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iC);
        for (oh5.l lVar17 : arrayList7) {
            linkedHashMap3.put((sj5.g) lVar17.f319908e, (sj5.g) lVar17.f319907d);
        }
        f24292l = linkedHashMap3;
    }
}
