package j70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f278059d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f278059d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f278059d;
        this.f278059d = i16 + 1;
        if (i16 == 0) {
            return w40.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
