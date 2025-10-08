package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329484d = 0;

    public i1(j1 j1Var, h1 h1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329484d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329484d;
        this.f329484d = i16 + 1;
        if (i16 == 0) {
            return dz0.n7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
