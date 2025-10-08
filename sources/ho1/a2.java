package ho1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f263620d = 0;

    public a2(b2 b2Var, z1 z1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f263620d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f263620d;
        this.f263620d = i16 + 1;
        if (i16 == 0) {
            return q2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
