package tj1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f364962d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f364962d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f364962d;
        this.f364962d = i16 + 1;
        if (i16 == 0) {
            return e.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
