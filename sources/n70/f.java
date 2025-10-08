package n70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f309181d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f309181d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f309181d;
        this.f309181d = i16 + 1;
        if (i16 == 0) {
            return m70.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
