package ac0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f2239d = 0;

    public q(r rVar, p pVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f2239d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f2239d;
        this.f2239d = i16 + 1;
        if (i16 == 0) {
            return g1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
