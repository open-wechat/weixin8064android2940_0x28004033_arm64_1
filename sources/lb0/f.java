package lb0;

import java.util.Iterator;
import kb0.s;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f297072d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f297072d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f297072d;
        this.f297072d = i16 + 1;
        if (i16 == 0) {
            return s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
