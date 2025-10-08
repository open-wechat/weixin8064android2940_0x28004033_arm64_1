package ss2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class b1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f358641d = 0;

    public b1(c1 c1Var, a1 a1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f358641d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f358641d;
        this.f358641d = i16 + 1;
        if (i16 == 0) {
            return e3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
