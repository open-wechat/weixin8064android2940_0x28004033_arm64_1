package mx2;

import java.util.Iterator;
import px2.h2;
import px2.p0;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f307498d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307498d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f307498d;
        this.f307498d = i16 + 1;
        if (i16 == 0) {
            return p0.INSTANCE;
        }
        if (i16 == 1) {
            return h2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
