package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314416d = 0;

    public p5(q5 q5Var, o5 o5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314416d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314416d;
        this.f314416d = i16 + 1;
        if (i16 == 0) {
            return la.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
