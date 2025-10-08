package q90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333725d = 0;

    public c2(d2 d2Var, b2 b2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333725d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333725d;
        this.f333725d = i16 + 1;
        if (i16 == 0) {
            return m4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
