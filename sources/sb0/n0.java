package sb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f354346d = 0;

    public n0(o0 o0Var, m0 m0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f354346d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f354346d;
        this.f354346d = i16 + 1;
        if (i16 == 0) {
            return v2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
