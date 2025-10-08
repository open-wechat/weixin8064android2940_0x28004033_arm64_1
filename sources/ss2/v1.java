package ss2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class v1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f358740d = 0;

    public v1(w1 w1Var, u1 u1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f358740d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f358740d;
        this.f358740d = i16 + 1;
        if (i16 == 0) {
            return o3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
