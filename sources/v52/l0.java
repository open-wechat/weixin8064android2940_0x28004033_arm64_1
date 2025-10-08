package v52;

import dz0.q7;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class l0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f378552d = 0;

    public l0(m0 m0Var, k0 k0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f378552d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f378552d;
        this.f378552d = i16 + 1;
        if (i16 == 0) {
            return q7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
