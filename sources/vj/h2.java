package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383083d = 0;

    public h2(i2 i2Var, g2 g2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383083d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383083d;
        this.f383083d = i16 + 1;
        if (i16 == 0) {
            return bl4.v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
