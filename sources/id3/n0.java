package id3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f269390d = 0;

    public n0(o0 o0Var, m0 m0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f269390d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f269390d;
        this.f269390d = i16 + 1;
        if (i16 == 0) {
            return n1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
