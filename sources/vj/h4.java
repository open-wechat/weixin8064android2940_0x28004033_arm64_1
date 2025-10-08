package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383086d = 0;

    public h4(i4 i4Var, g4 g4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383086d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383086d;
        this.f383086d = i16 + 1;
        if (i16 == 0) {
            return pa0.g3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
