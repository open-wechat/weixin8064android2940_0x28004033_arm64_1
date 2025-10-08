package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314246d = 0;

    public h5(i5 i5Var, g5 g5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314246d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314246d;
        this.f314246d = i16 + 1;
        if (i16 == 0) {
            return f9.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
