package pn3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329075d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329075d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329075d;
        this.f329075d = i16 + 1;
        if (i16 == 0) {
            return b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
