package qb0;

import java.util.Iterator;
import pb0.c3;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f334122d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f334122d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f334122d;
        this.f334122d = i16 + 1;
        if (i16 == 0) {
            return c3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
