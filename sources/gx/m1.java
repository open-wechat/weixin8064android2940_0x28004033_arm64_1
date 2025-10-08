package gx;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f256717d = 0;

    public m1(n1 n1Var, l1 l1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f256717d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f256717d;
        this.f256717d = i16 + 1;
        if (i16 == 0) {
            return f2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
