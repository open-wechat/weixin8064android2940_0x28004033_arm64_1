package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383001d = 0;

    public d4(e4 e4Var, c4 c4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383001d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383001d;
        this.f383001d = i16 + 1;
        if (i16 == 0) {
            return pa0.e3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
