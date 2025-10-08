package wr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f416682d = 0;

    public v0(w0 w0Var, u0 u0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f416682d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f416682d;
        this.f416682d = i16 + 1;
        if (i16 == 0) {
            return x3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
