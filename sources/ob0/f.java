package ob0;

import java.util.Iterator;
import nb0.p;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f317647d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f317647d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f317647d;
        this.f317647d = i16 + 1;
        if (i16 == 0) {
            return p.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
