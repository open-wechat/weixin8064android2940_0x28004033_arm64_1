package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383222d = 0;

    public n5(o5 o5Var, m5 m5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383222d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383222d;
        this.f383222d = i16 + 1;
        if (i16 == 0) {
            return pa0.b4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
