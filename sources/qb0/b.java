package qb0;

import java.util.Iterator;
import pb0.u1;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f334119d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f334119d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f334119d;
        this.f334119d = i16 + 1;
        if (i16 == 0) {
            return u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
