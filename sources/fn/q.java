package fn;

import java.util.Iterator;

/* loaded from: classes.dex */
public class q implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f231917d = 0;

    public q(r rVar, p pVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f231917d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f231917d;
        this.f231917d = i16 + 1;
        if (i16 == 0) {
            return i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
