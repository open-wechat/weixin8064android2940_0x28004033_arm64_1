package d80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f208904d = 0;

    public q1(r1 r1Var, p1 p1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f208904d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f208904d;
        this.f208904d = i16 + 1;
        if (i16 == 0) {
            return t2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
