package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h6 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383089d = 0;

    public h6(i6 i6Var, g6 g6Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383089d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383089d;
        this.f383089d = i16 + 1;
        if (i16 == 0) {
            return vi4.x0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
