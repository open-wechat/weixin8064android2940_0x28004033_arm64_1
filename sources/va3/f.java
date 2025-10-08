package va3;

import java.util.Iterator;

/* loaded from: classes.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f380623d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f380623d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f380623d;
        this.f380623d = i16 + 1;
        if (i16 == 0) {
            return m0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
