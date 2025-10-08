package qt0;

import java.util.Iterator;

/* loaded from: classes.dex */
public class m0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f339640d = 0;

    public m0(n0 n0Var, l0 l0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f339640d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f339640d;
        this.f339640d = i16 + 1;
        if (i16 == 0) {
            return q1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
