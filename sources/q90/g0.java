package q90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333752d = 0;

    public g0(h0 h0Var, f0 f0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333752d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333752d;
        this.f333752d = i16 + 1;
        if (i16 == 0) {
            return j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
