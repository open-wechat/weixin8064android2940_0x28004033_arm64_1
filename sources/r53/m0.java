package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f342412d = 0;

    public m0(n0 n0Var, l0 l0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342412d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342412d;
        this.f342412d = i16 + 1;
        if (i16 == 0) {
            return lo.i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
