package lj;

import java.util.Iterator;

/* loaded from: classes.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f298325d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f298325d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f298325d;
        this.f298325d = i16 + 1;
        if (i16 == 0) {
            return g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
