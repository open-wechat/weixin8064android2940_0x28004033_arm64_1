package xe3;

import java.util.Iterator;
import we3.p;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f422876d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f422876d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f422876d;
        this.f422876d = i16 + 1;
        if (i16 == 0) {
            return p.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
