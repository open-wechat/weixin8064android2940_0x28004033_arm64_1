package x90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f421554d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f421554d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f421554d;
        this.f421554d = i16 + 1;
        if (i16 == 0) {
            return ww.l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
