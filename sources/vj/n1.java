package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383216d = 0;

    public n1(o1 o1Var, m1 m1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383216d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383216d;
        this.f383216d = i16 + 1;
        if (i16 == 0) {
            return es1.l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
