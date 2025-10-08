package ro4;

import java.util.Iterator;
import qo4.s;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f347643d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f347643d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f347643d;
        this.f347643d = i16 + 1;
        if (i16 == 0) {
            return s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
