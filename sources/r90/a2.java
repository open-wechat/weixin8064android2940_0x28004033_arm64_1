package r90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343452d = 0;

    public a2(b2 b2Var, z1 z1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343452d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343452d;
        this.f343452d = i16 + 1;
        if (i16 == 0) {
            return q90.s4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
