package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314345d = 0;

    public n6(o6 o6Var, m6 m6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314345d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314345d;
        this.f314345d = i16 + 1;
        if (i16 == 0) {
            return ic.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
