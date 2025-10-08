package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314342d = 0;

    public n4(o4 o4Var, m4 m4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314342d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314342d;
        this.f314342d = i16 + 1;
        if (i16 == 0) {
            return ho1.i0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
