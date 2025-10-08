package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x5 implements Iterator {

    /* renamed from: d */
    public int f314539d = 0;

    public x5(y5 y5Var, w5 w5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314539d < 5;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314539d;
        this.f314539d = i16 + 1;
        if (i16 == 0) {
            return a54.e0.INSTANCE;
        }
        if (i16 == 1) {
            return nx0.c0.INSTANCE;
        }
        if (i16 == 2) {
            return uj1.q.INSTANCE;
        }
        if (i16 == 3) {
            return hw2.h0.INSTANCE;
        }
        if (i16 == 4) {
            return com.tencent.mm.plugin.finder.service.y2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 5");
    }
}
