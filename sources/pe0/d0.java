package pe0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f326700d = 0;

    public d0(e0 e0Var, c0 c0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f326700d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f326700d;
        this.f326700d = i16 + 1;
        if (i16 == 0) {
            return qy2.h.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
