package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383004d = 0;

    public d6(e6 e6Var, c6 c6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383004d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383004d;
        this.f383004d = i16 + 1;
        if (i16 == 0) {
            return pa0.n4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
