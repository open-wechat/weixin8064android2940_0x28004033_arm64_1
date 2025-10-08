package ug3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f372879d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f372879d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f372879d;
        this.f372879d = i16 + 1;
        if (i16 == 0) {
            return u.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
