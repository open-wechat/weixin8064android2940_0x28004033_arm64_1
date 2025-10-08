package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343529d = 0;

    public u0(v0 v0Var, t0 t0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343529d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343529d;
        this.f343529d = i16 + 1;
        if (i16 == 0) {
            return q90.c4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
