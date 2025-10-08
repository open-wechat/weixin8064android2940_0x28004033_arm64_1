package mx0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f307424d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307424d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f307424d;
        this.f307424d = i16 + 1;
        if (i16 == 0) {
            return rx0.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
