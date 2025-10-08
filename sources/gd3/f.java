package gd3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f237604d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f237604d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f237604d;
        this.f237604d = i16 + 1;
        if (i16 == 0) {
            return ed3.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
