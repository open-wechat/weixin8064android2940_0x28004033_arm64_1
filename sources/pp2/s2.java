package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329576d = 0;

    public s2(t2 t2Var, r2 r2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329576d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329576d;
        this.f329576d = i16 + 1;
        if (i16 == 0) {
            return f12.n2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
