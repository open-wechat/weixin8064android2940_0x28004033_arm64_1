package gq3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f255460d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f255460d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f255460d;
        this.f255460d = i16 + 1;
        if (i16 == 0) {
            return p.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
