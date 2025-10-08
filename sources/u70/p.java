package u70;

import java.util.Iterator;

/* loaded from: classes.dex */
public class p implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f370562d = 0;

    public p(q qVar, o oVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f370562d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f370562d;
        this.f370562d = i16 + 1;
        if (i16 == 0) {
            return d3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
