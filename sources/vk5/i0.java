package vk5;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class i0 implements Iterator, ei5.a {

    /* renamed from: d */
    public final Iterator f384136d;

    /* renamed from: e */
    public final /* synthetic */ j0 f384137e;

    public i0(j0 j0Var) {
        this.f384137e = j0Var;
        this.f384136d = j0Var.f384141a.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f384136d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.f384137e.f384142b.invoke(this.f384136d.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
