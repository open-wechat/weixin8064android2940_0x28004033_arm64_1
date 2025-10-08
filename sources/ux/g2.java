package ux;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f376566d = 0;

    public g2(h2 h2Var, f2 f2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f376566d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f376566d;
        this.f376566d = i16 + 1;
        if (i16 == 0) {
            return v0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
