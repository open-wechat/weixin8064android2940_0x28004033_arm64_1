package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f342392d = 0;

    public g1(h1 h1Var, f1 f1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342392d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342392d;
        this.f342392d = i16 + 1;
        if (i16 == 0) {
            return dv0.m1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
