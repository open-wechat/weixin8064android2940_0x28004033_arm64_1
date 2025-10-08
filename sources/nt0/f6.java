package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314221d = 0;

    public f6(g6 g6Var, e6 e6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314221d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314221d;
        this.f314221d = i16 + 1;
        if (i16 == 0) {
            return i43.q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
