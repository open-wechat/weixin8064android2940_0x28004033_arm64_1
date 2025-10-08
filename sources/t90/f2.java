package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362476d = 0;

    public f2(g2 g2Var, e2 e2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362476d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362476d;
        this.f362476d = i16 + 1;
        if (i16 == 0) {
            return k5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
