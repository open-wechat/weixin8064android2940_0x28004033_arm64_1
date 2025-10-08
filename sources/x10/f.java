package x10;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f419368d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f419368d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f419368d;
        this.f419368d = i16 + 1;
        if (i16 == 0) {
            return b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
