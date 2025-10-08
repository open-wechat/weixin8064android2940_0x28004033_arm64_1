package va0;

import java.util.Iterator;
import ua0.f;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f380522d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f380522d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f380522d;
        this.f380522d = i16 + 1;
        if (i16 == 0) {
            return f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
