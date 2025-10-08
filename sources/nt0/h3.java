package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314243d = 0;

    public h3(i3 i3Var, g3 g3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314243d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314243d;
        this.f314243d = i16 + 1;
        if (i16 == 0) {
            return m0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
