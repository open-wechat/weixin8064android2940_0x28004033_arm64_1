package ox;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f322786d = 0;

    public j1(k1 k1Var, i1 i1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f322786d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f322786d;
        this.f322786d = i16 + 1;
        if (i16 == 0) {
            return cz.g0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
