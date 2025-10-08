package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f382952d = 0;

    public b3(c3 c3Var, a3 a3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f382952d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f382952d;
        this.f382952d = i16 + 1;
        if (i16 == 0) {
            return h74.z.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
