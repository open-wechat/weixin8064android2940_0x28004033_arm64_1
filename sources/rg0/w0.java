package rg0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w0 implements Iterator {

    /* renamed from: d */
    public int f345587d = 0;

    public w0(x0 x0Var, v0 v0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f345587d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f345587d;
        this.f345587d = i16 + 1;
        if (i16 == 0) {
            return qt0.n1.INSTANCE;
        }
        if (i16 == 1) {
            return s90.j0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
