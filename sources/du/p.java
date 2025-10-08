package du;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f216032d = 0;

    public p(q qVar, o oVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f216032d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f216032d;
        this.f216032d = i16 + 1;
        if (i16 == 0) {
            return f0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
