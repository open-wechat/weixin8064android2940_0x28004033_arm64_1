package rn0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s0 implements Iterator {

    /* renamed from: d */
    public int f347533d = 0;

    public s0(t0 t0Var, r0 r0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f347533d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f347533d;
        this.f347533d = i16 + 1;
        if (i16 == 0) {
            return zb0.h1.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.feature.app.extension.c.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
