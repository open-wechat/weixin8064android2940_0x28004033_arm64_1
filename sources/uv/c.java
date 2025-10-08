package uv;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f376167d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f376167d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f376167d;
        this.f376167d = i16 + 1;
        if (i16 == 0) {
            return tv.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
