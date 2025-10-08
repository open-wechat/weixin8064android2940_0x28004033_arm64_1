package tb0;

import java.util.Iterator;
import sb0.d3;

/* loaded from: classes5.dex */
public class l0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362977d = 0;

    public l0(m0 m0Var, k0 k0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362977d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362977d;
        this.f362977d = i16 + 1;
        if (i16 == 0) {
            return d3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
