package xm3;

import java.util.Iterator;
import v80.p2;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f425334d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f425334d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f425334d;
        this.f425334d = i16 + 1;
        if (i16 == 0) {
            return p2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
