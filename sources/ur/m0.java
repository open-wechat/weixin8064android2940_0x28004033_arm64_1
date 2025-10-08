package ur;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f375200d = 0;

    public m0(n0 n0Var, l0 l0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f375200d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f375200d;
        this.f375200d = i16 + 1;
        if (i16 == 0) {
            return s1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
