package xb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f422133d = 0;

    public t1(u1 u1Var, s1 s1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f422133d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f422133d;
        this.f422133d = i16 + 1;
        if (i16 == 0) {
            return a4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
