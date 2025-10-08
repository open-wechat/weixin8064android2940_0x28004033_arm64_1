package tt;

import java.util.Iterator;
import sg1.u1;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f366887d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f366887d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f366887d;
        this.f366887d = i16 + 1;
        if (i16 == 0) {
            return u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
