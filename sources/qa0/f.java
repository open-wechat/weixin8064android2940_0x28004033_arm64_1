package qa0;

import java.util.Iterator;
import s74.n0;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f334033d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f334033d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f334033d;
        this.f334033d = i16 + 1;
        if (i16 == 0) {
            return n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
