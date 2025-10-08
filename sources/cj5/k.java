package cj5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public abstract class k {

    /* renamed from: a */
    public static final Map f24305a;

    /* renamed from: b */
    public static final Map f24306b;

    /* renamed from: c */
    public static final Set f24307c;

    /* renamed from: d */
    public static final Set f24308d;

    static {
        sj5.e eVar = qi5.w.f337540k;
        oh5.l lVar = new oh5.l(l.a(eVar, TPReportKeys.PlayerStep.PLAYER_TRACK_NAME), qi5.x.f337559d);
        oh5.l lVar2 = new oh5.l(l.a(eVar, "ordinal"), sj5.g.k("ordinal"));
        oh5.l lVar3 = new oh5.l(qi5.w.C.c(sj5.g.k("size")), sj5.g.k("size"));
        sj5.c cVar = qi5.w.G;
        Map mapJ = ph5.c1.j(lVar, lVar2, lVar3, new oh5.l(cVar.c(sj5.g.k("size")), sj5.g.k("size")), new oh5.l(l.a(qi5.w.f337535f, "length"), sj5.g.k("length")), new oh5.l(cVar.c(sj5.g.k("keys")), sj5.g.k("keySet")), new oh5.l(cVar.c(sj5.g.k("values")), sj5.g.k("values")), new oh5.l(cVar.c(sj5.g.k("entries")), sj5.g.k("entrySet")));
        f24305a = mapJ;
        Set<Map.Entry> setEntrySet = mapJ.entrySet();
        ArrayList arrayList = new ArrayList(ph5.d0.q(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new oh5.l(((sj5.c) entry.getKey()).f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            oh5.l lVar4 = (oh5.l) it.next();
            sj5.g gVar = (sj5.g) lVar4.f319908e;
            Object arrayList2 = linkedHashMap.get(gVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(gVar, arrayList2);
            }
            ((List) arrayList2).add((sj5.g) lVar4.f319907d);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ph5.b1.c(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), ph5.n0.O((Iterable) entry2.getValue()));
        }
        f24306b = linkedHashMap2;
        Map map = f24305a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            si5.d dVar = si5.d.f356677a;
            sj5.e eVarI = ((sj5.c) entry3.getKey()).e().i();
            kotlin.jvm.internal.o.f(eVarI, "toUnsafe(...)");
            sj5.b bVarG = dVar.g(eVarI);
            kotlin.jvm.internal.o.d(bVarG);
            linkedHashSet.add(bVarG.b().c((sj5.g) entry3.getValue()));
        }
        Set setKeySet = f24305a.keySet();
        f24307c = setKeySet;
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(setKeySet, 10));
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((sj5.c) it5.next()).f());
        }
        f24308d = ph5.n0.V0(arrayList3);
    }
}
