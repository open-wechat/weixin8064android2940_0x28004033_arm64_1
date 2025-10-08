package ux;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f376654d = 0;

    public s2(t2 t2Var, r2 r2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f376654d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f376654d;
        this.f376654d = i16 + 1;
        if (i16 == 0) {
            return g1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
