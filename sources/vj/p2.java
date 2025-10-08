package vj;

import dz0.wa;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class p2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383268d = 0;

    public p2(q2 q2Var, o2 o2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383268d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383268d;
        this.f383268d = i16 + 1;
        if (i16 == 0) {
            return wa.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
