package la;

import java.util.AbstractCollection;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class u extends AbstractCollection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f296958d;

    public u(z zVar) {
        this.f296958d = zVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f296958d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f296958d.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f296958d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new t(this.f296958d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f296958d.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return z.a(this).toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return z.a(this).toArray(objArr);
    }
}
