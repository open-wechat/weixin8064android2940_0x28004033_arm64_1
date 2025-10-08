package n80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f309377d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f309377d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f309377d;
        this.f309377d = i16 + 1;
        if (i16 == 0) {
            return kb0.o.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
