package gv;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d */
    public int f256266d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f256266d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f256266d;
        this.f256266d = i16 + 1;
        if (i16 == 0) {
            return t1.INSTANCE;
        }
        if (i16 == 1) {
            return g0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
