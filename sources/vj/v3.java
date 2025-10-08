package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383314d = 0;

    public v3(w3 w3Var, u3 u3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383314d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383314d;
        this.f383314d = i16 + 1;
        if (i16 == 0) {
            return pa0.a3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
