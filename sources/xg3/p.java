package xg3;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class p implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f423501d = 0;

    public p(q qVar, o oVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f423501d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f423501d;
        this.f423501d = i16 + 1;
        if (i16 == 0) {
            return ug3.u.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
