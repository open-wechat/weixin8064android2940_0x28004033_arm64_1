package p53;

import a50.d2;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class i0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f324436d = 0;

    public i0(j0 j0Var, h0 h0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f324436d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f324436d;
        this.f324436d = i16 + 1;
        if (i16 == 0) {
            return d2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
