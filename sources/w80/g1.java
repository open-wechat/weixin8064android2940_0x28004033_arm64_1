package w80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f389733d = 0;

    public g1(h1 h1Var, f1 f1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f389733d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f389733d;
        this.f389733d = i16 + 1;
        if (i16 == 0) {
            return v80.t2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
