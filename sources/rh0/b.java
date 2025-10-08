package rh0;

import java.util.Iterator;
import qh0.f;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f345936d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f345936d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f345936d;
        this.f345936d = i16 + 1;
        if (i16 == 0) {
            return f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
