package r53;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f342379d = 0;

    public c1(d1 d1Var, b1 b1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342379d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f342379d;
        this.f342379d = i16 + 1;
        if (i16 == 0) {
            return ap3.g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
