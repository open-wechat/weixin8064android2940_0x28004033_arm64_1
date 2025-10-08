package d80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f208854d = 0;

    public e1(f1 f1Var, d1 d1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f208854d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f208854d;
        this.f208854d = i16 + 1;
        if (i16 == 0) {
            return k2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
