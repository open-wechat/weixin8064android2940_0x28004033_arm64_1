package fc5;

import java.util.Iterator;
import rh2.h;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f227794d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f227794d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f227794d;
        this.f227794d = i16 + 1;
        if (i16 == 0) {
            return h.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
