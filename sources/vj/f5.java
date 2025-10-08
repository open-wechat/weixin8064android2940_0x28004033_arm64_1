package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f5 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383044d = 0;

    public f5(g5 g5Var, e5 e5Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383044d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383044d;
        this.f383044d = i16 + 1;
        if (i16 == 0) {
            return fb3.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
