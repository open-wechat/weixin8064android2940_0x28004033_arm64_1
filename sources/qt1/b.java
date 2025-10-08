package qt1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f339685d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f339685d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f339685d;
        this.f339685d = i16 + 1;
        if (i16 == 0) {
            return nt1.d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
