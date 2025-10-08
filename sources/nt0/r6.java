package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314440d = 0;

    public r6(s6 s6Var, q6 q6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314440d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314440d;
        this.f314440d = i16 + 1;
        if (i16 == 0) {
            return pc.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
