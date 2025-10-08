package jm;

import java.util.Iterator;

/* loaded from: classes.dex */
public class e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f280936d = 0;

    public e(f fVar, d dVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f280936d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f280936d;
        this.f280936d = i16 + 1;
        if (i16 == 0) {
            return c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
