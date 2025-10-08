package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343497d = 0;

    public m2(n2 n2Var, l2 l2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343497d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343497d;
        this.f343497d = i16 + 1;
        if (i16 == 0) {
            return q90.w4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
