package n70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f309178d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f309178d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f309178d;
        this.f309178d = i16 + 1;
        if (i16 == 0) {
            return m70.d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
