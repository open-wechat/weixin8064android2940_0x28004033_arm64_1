package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343524d = 0;

    public s1(t1 t1Var, r1 r1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343524d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343524d;
        this.f343524d = i16 + 1;
        if (i16 == 0) {
            return q90.o4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
