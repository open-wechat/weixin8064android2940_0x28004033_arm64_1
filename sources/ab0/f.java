package ab0;

import ca4.e0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f2131d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f2131d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f2131d;
        this.f2131d = i16 + 1;
        if (i16 == 0) {
            return e0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
