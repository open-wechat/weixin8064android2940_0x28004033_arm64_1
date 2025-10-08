package vr;

import java.util.Iterator;

/* loaded from: classes.dex */
public class f1 implements Iterator {

    /* renamed from: d */
    public int f385545d = 0;

    public f1(g1 g1Var, e1 e1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f385545d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f385545d;
        this.f385545d = i16 + 1;
        if (i16 == 0) {
            return yg3.f.INSTANCE;
        }
        if (i16 == 1) {
            return z70.n.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
