package su1;

import java.util.Iterator;
import xu1.x;

/* loaded from: classes5.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f359017d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f359017d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f359017d;
        this.f359017d = i16 + 1;
        if (i16 == 0) {
            return x.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
