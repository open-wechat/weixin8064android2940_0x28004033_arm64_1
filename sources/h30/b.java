package h30;

import java.util.Iterator;
import u30.t;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f258631d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f258631d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f258631d;
        this.f258631d = i16 + 1;
        if (i16 == 0) {
            return t.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
