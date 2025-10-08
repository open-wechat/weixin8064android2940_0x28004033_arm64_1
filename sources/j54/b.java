package j54;

import java.util.Comparator;

/* loaded from: classes9.dex */
public final class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        r44.e eVar = (r44.e) obj2;
        r44.e eVar2 = (r44.e) obj;
        return rh5.a.b(Integer.valueOf(eVar.f341982b.size() > 0 ? ((b64.f) eVar.f341982b.get(0)).field_CreateTime : 0), Integer.valueOf(eVar2.f341982b.size() > 0 ? ((b64.f) eVar2.f341982b.get(0)).field_CreateTime : 0));
    }
}
