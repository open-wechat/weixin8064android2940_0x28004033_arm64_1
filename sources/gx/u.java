package gx;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f256737d = 0;

    public u(v vVar, t tVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f256737d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f256737d;
        this.f256737d = i16 + 1;
        if (i16 == 0) {
            return d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
