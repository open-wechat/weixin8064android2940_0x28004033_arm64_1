package b50;

import java.util.Iterator;

/* loaded from: classes.dex */
public class l0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f12576d = 0;

    public l0(m0 m0Var, k0 k0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f12576d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f12576d;
        this.f12576d = i16 + 1;
        if (i16 == 0) {
            return v1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
