package t60;

import java.util.Iterator;
import u60.o;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f361750d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f361750d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f361750d;
        this.f361750d = i16 + 1;
        if (i16 == 0) {
            return o.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
