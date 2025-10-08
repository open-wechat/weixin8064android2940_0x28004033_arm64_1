package ve;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.c1;
import ph5.d0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f381187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f381187d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        Map map = this.f381187d.f381189b;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            long j16 = 0;
            for (t tVar : (List) entry.getValue()) {
                j16 += tVar.f381220c - tVar.f381219b;
            }
            arrayList.add(new b(str, j16));
        }
        List<b> listD0 = n0.D0(arrayList, new f());
        ArrayList arrayList2 = new ArrayList(d0.q(listD0, 10));
        for (b bVar : listD0) {
            arrayList2.add(new oh5.l(bVar.f381180a, bVar));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c1.m(linkedHashMap, arrayList2);
        return linkedHashMap;
    }
}
