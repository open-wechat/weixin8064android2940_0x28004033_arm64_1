package ju;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f284128d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f284128d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f284128d;
        this.f284128d = i16 + 1;
        if (i16 == 0) {
            return mu.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
