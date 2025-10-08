package jr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f282383d = 0;

    public n0(o0 o0Var, m0 m0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f282383d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f282383d;
        this.f282383d = i16 + 1;
        if (i16 == 0) {
            return i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
