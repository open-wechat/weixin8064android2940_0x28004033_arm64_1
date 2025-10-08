package q90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333783d = 0;

    public k2(l2 l2Var, j2 j2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333783d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333783d;
        this.f333783d = i16 + 1;
        if (i16 == 0) {
            return q4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
