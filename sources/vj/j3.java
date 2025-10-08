package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383119d = 0;

    public j3(k3 k3Var, i3 i3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383119d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383119d;
        this.f383119d = i16 + 1;
        if (i16 == 0) {
            return f74.x3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
