package i90;

import h90.f1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f268498d = 0;

    public b0(c0 c0Var, a0 a0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f268498d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f268498d;
        this.f268498d = i16 + 1;
        if (i16 == 0) {
            return f1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
