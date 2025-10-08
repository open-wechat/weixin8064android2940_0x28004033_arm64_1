package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343467d = 0;

    public e2(f2 f2Var, d2 d2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343467d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343467d;
        this.f343467d = i16 + 1;
        if (i16 == 0) {
            return sy3.k0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
