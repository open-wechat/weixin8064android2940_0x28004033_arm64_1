package ox;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f322778d = 0;

    public h0(i0 i0Var, g0 g0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f322778d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f322778d;
        this.f322778d = i16 + 1;
        if (i16 == 0) {
            return nx.v0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
