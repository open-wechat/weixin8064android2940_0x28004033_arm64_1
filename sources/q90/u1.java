package q90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333838d = 0;

    public u1(v1 v1Var, t1 t1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333838d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333838d;
        this.f333838d = i16 + 1;
        if (i16 == 0) {
            return i4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
