package ok0;

import java.util.Iterator;
import nk0.b0;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f320329d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f320329d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f320329d;
        this.f320329d = i16 + 1;
        if (i16 == 0) {
            return b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
