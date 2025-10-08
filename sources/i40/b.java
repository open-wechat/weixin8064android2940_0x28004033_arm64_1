package i40;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f266617d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f266617d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f266617d;
        this.f266617d = i16 + 1;
        if (i16 == 0) {
            return u03.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
