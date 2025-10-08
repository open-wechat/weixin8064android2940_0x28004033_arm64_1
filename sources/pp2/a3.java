package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329406d = 0;

    public a3(b3 b3Var, z2 z2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329406d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329406d;
        this.f329406d = i16 + 1;
        if (i16 == 0) {
            return bl2.q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
