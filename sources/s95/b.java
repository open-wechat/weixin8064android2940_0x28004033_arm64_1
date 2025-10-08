package s95;

import java.util.Iterator;
import u75.o4;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f354109d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f354109d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f354109d;
        this.f354109d = i16 + 1;
        if (i16 == 0) {
            return o4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
