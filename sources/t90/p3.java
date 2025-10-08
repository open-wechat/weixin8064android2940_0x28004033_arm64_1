package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362562d = 0;

    public p3(q3 q3Var, o3 o3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362562d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362562d;
        this.f362562d = i16 + 1;
        if (i16 == 0) {
            return d6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
