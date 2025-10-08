package tr;

import java.util.Iterator;
import zf0.m;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f366710d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f366710d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f366710d;
        this.f366710d = i16 + 1;
        if (i16 == 0) {
            return m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
