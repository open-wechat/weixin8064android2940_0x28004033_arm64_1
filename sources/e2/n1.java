package e2;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class n1 implements Iterator, ei5.a {

    /* renamed from: d */
    public final Iterator f217906d;

    public n1(o1 o1Var) {
        this.f217906d = o1Var.f217922p.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f217906d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return (q1) this.f217906d.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
