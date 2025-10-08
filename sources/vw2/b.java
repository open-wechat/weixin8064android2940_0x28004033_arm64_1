package vw2;

import java.util.Iterator;
import uw2.i;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f387028d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387028d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387028d;
        this.f387028d = i16 + 1;
        if (i16 == 0) {
            return i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
