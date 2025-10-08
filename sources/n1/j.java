package n1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class j extends ph5.n {

    /* renamed from: d, reason: collision with root package name */
    public final f f308086d;

    public j(f builder) {
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f308086d = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f308086d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f308086d.containsKey(obj);
    }

    @Override // ph5.n
    public int d() {
        f fVar = this.f308086d;
        fVar.getClass();
        return fVar.f308079i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new k(this.f308086d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        f fVar = this.f308086d;
        if (!fVar.containsKey(obj)) {
            return false;
        }
        fVar.remove(obj);
        return true;
    }
}
