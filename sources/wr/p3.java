package wr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f416643d = 0;

    public p3(q3 q3Var, o3 o3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f416643d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f416643d;
        this.f416643d = i16 + 1;
        if (i16 == 0) {
            return a6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
