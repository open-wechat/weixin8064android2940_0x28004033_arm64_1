package v20;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f377907d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f377907d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f377907d;
        this.f377907d = i16 + 1;
        if (i16 == 0) {
            return u20.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
