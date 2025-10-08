package n1;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class l extends ph5.k {

    /* renamed from: d, reason: collision with root package name */
    public final f f308087d;

    public l(f builder) {
        kotlin.jvm.internal.o.g(builder, "builder");
        this.f308087d = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f308087d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f308087d.containsValue(obj);
    }

    @Override // ph5.k
    public int d() {
        f fVar = this.f308087d;
        fVar.getClass();
        return fVar.f308079i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new m(this.f308087d);
    }
}
