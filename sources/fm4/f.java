package fm4;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f231884d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f231884d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f231884d;
        this.f231884d = i16 + 1;
        if (i16 == 0) {
            return q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
