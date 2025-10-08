package h21;

import java.util.Iterator;

/* loaded from: classes.dex */
public class r1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f258365d = 0;

    public r1(s1 s1Var, q1 q1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f258365d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f258365d;
        this.f258365d = i16 + 1;
        if (i16 == 0) {
            return q2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
