package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383303d = 0;

    public t4(u4 u4Var, s4 s4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383303d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383303d;
        this.f383303d = i16 + 1;
        if (i16 == 0) {
            return pa0.l3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
