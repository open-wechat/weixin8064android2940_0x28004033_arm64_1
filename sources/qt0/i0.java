package qt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f339630d = 0;

    public i0(j0 j0Var, h0 h0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f339630d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f339630d;
        this.f339630d = i16 + 1;
        if (i16 == 0) {
            return n1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
