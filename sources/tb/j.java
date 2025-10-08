package tb;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes11.dex */
public final class j extends e implements SortedMap {

    /* renamed from: h */
    public SortedSet f362921h;

    /* renamed from: i */
    public final /* synthetic */ r f362922i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar, SortedMap sortedMap) {
        super(rVar, sortedMap);
        this.f362922i = rVar;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return ((SortedMap) this.f362905f).comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return ((SortedMap) this.f362905f).firstKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return new j(this.f362922i, ((SortedMap) this.f362905f).headMap(obj));
    }

    @Override // tb.e, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        SortedSet sortedSet = this.f362921h;
        if (sortedSet != null) {
            return sortedSet;
        }
        k kVar = new k(this.f362922i, (SortedMap) this.f362905f);
        this.f362921h = kVar;
        return kVar;
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return ((SortedMap) this.f362905f).lastKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return new j(this.f362922i, ((SortedMap) this.f362905f).subMap(obj, obj2));
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return new j(this.f362922i, ((SortedMap) this.f362905f).tailMap(obj));
    }
}
