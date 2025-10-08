package p53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f324431d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f324431d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f324431d;
        this.f324431d = i16 + 1;
        if (i16 == 0) {
            return o53.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
