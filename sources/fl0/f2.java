package fl0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f231055d = 0;

    public f2(g2 g2Var, e2 e2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f231055d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f231055d;
        this.f231055d = i16 + 1;
        if (i16 == 0) {
            return a7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
