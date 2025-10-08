package ln;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f298807d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f298807d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f298807d;
        this.f298807d = i16 + 1;
        if (i16 == 0) {
            return fx4.i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
