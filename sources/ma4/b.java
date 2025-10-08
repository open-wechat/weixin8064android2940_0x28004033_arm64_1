package ma4;

import java.util.Iterator;
import la4.q;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f303709d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f303709d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f303709d;
        this.f303709d = i16 + 1;
        if (i16 == 0) {
            return q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
