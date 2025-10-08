package fy;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f234007d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f234007d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f234007d;
        this.f234007d = i16 + 1;
        if (i16 == 0) {
            return q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
