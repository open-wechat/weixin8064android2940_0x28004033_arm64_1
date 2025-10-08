package i90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f268538d = 0;

    public p(q qVar, o oVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f268538d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f268538d;
        this.f268538d = i16 + 1;
        if (i16 == 0) {
            return h90.v0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
