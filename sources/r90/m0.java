package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343494d = 0;

    public m0(n0 n0Var, l0 l0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343494d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343494d;
        this.f343494d = i16 + 1;
        if (i16 == 0) {
            return q90.y3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
