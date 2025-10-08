package cb1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f21500d = 0;

    public a2(b2 b2Var, z1 z1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f21500d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f21500d;
        this.f21500d = i16 + 1;
        if (i16 == 0) {
            return f3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
