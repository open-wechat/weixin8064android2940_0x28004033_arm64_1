package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383311d = 0;

    public v1(w1 w1Var, u1 u1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383311d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383311d;
        this.f383311d = i16 + 1;
        if (i16 == 0) {
            return br.r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
