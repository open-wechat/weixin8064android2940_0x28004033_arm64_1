package i90;

import h90.i1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f268518d = 0;

    public f0(g0 g0Var, e0 e0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f268518d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f268518d;
        this.f268518d = i16 + 1;
        if (i16 == 0) {
            return i1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
