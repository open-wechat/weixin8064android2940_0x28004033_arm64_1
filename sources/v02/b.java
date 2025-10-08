package v02;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f377715d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f377715d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f377715d;
        this.f377715d = i16 + 1;
        if (i16 == 0) {
            return f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
