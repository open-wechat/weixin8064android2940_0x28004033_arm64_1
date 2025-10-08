package tb;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes11.dex */
public final class k extends h implements SortedSet {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f362923f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, SortedMap sortedMap) {
        super(rVar, sortedMap);
        this.f362923f = rVar;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedMap) this.f362914d).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return ((SortedMap) this.f362914d).firstKey();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new k(this.f362923f, ((SortedMap) this.f362914d).headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return ((SortedMap) this.f362914d).lastKey();
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new k(this.f362923f, ((SortedMap) this.f362914d).subMap(obj, obj2));
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new k(this.f362923f, ((SortedMap) this.f362914d).tailMap(obj));
    }
}
