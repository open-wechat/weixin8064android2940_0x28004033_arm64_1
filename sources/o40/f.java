package o40;

import java.util.Iterator;
import n40.o;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f316454d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f316454d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f316454d;
        this.f316454d = i16 + 1;
        if (i16 == 0) {
            return o.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
