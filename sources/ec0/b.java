package ec0;

import dc0.w;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f220394d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f220394d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f220394d;
        this.f220394d = i16 + 1;
        if (i16 == 0) {
            return w.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
