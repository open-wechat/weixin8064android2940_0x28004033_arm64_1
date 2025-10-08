package v40;

import java.util.Iterator;
import u40.n0;

/* loaded from: classes5.dex */
public class k implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f378206d = 0;

    public k(l lVar, j jVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f378206d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f378206d;
        this.f378206d = i16 + 1;
        if (i16 == 0) {
            return n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
