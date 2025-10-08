package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383271d = 0;

    public p4(q4 q4Var, o4 o4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383271d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383271d;
        this.f383271d = i16 + 1;
        if (i16 == 0) {
            return pa0.j3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
