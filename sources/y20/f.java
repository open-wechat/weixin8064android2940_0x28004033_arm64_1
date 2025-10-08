package y20;

import java.util.Iterator;
import my2.y;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f428759d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f428759d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f428759d;
        this.f428759d = i16 + 1;
        if (i16 == 0) {
            return y.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
