package r90;

import java.util.Iterator;
import q90.y4;

/* loaded from: classes5.dex */
public class q2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343520d = 0;

    public q2(r2 r2Var, p2 p2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343520d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343520d;
        this.f343520d = i16 + 1;
        if (i16 == 0) {
            return y4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
