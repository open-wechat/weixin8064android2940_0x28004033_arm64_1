package wj;

import java.util.Iterator;
import xt.h2;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f392463d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f392463d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f392463d;
        this.f392463d = i16 + 1;
        if (i16 == 0) {
            return h2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
