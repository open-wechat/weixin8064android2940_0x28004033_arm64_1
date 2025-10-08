package mw0;

import java.util.Iterator;
import zt.g0;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f307364d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307364d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f307364d;
        this.f307364d = i16 + 1;
        if (i16 == 0) {
            return g0.INSTANCE;
        }
        if (i16 == 1) {
            return zr.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
