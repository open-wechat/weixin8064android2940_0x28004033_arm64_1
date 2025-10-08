package r7;

import java.util.Iterator;

/* loaded from: classes14.dex */
public class b implements Iterator {

    /* renamed from: d */
    public final /* synthetic */ Iterator f342894d;

    public b(c cVar, Iterator it) {
        this.f342894d = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342894d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return (l) this.f342894d.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
