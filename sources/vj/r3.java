package vj;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f383289d = 0;

    public r3(s3 s3Var, q3 q3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f383289d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f383289d;
        this.f383289d = i16 + 1;
        if (i16 == 0) {
            return pa0.l2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
