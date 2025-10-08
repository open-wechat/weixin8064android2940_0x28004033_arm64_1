package q53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333322d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333322d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333322d;
        this.f333322d = i16 + 1;
        if (i16 == 0) {
            return q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
