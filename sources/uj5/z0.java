package uj5;

import java.util.Iterator;

/* loaded from: classes11.dex */
public class z0 implements Iterator {

    /* renamed from: d */
    public final Iterator f373542d;

    public z0(a1 a1Var) {
        this.f373542d = a1Var.f373439d.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f373542d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return (String) this.f373542d.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
