package r90;

import java.util.Iterator;
import q90.a5;

/* loaded from: classes5.dex */
public class u2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f343532d = 0;

    public u2(v2 v2Var, t2 t2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f343532d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f343532d;
        this.f343532d = i16 + 1;
        if (i16 == 0) {
            return a5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
