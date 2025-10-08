package ux;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f376670d = 0;

    public w2(x2 x2Var, v2 v2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f376670d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f376670d;
        this.f376670d = i16 + 1;
        if (i16 == 0) {
            return r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
