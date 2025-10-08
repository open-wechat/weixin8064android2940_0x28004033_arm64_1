package ou;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f322368d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f322368d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f322368d;
        this.f322368d = i16 + 1;
        if (i16 == 0) {
            return w0.INSTANCE;
        }
        if (i16 == 1) {
            return e1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
