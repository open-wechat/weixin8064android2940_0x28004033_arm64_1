package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class x4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383326d = 0;

    public x4(y4 y4Var, w4 w4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383326d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383326d;
        this.f383326d = i16 + 1;
        if (i16 == 0) {
            return pa0.o3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
