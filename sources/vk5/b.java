package vk5;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class b implements Iterator, ei5.a {

    /* renamed from: d */
    public final Iterator f384103d;

    /* renamed from: e */
    public int f384104e;

    public b(c cVar) {
        this.f384103d = cVar.f384106a.iterator();
        this.f384104e = cVar.f384107b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Iterator it;
        while (true) {
            int i16 = this.f384104e;
            it = this.f384103d;
            if (i16 <= 0 || !it.hasNext()) {
                break;
            }
            it.next();
            this.f384104e--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Iterator it;
        while (true) {
            int i16 = this.f384104e;
            it = this.f384103d;
            if (i16 <= 0 || !it.hasNext()) {
                break;
            }
            it.next();
            this.f384104e--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
