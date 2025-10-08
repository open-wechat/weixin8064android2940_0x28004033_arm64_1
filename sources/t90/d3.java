package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362461d = 0;

    public d3(e3 e3Var, c3 c3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362461d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362461d;
        this.f362461d = i16 + 1;
        if (i16 == 0) {
            return x5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
