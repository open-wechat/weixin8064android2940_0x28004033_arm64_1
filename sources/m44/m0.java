package m44;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f302532d = 0;

    public m0(n0 n0Var, l0 l0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f302532d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f302532d;
        this.f302532d = i16 + 1;
        if (i16 == 0) {
            return o2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
