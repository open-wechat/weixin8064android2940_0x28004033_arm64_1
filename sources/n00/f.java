package n00;

import java.util.Iterator;
import m53.w;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f307904d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f307904d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f307904d;
        this.f307904d = i16 + 1;
        if (i16 == 0) {
            return w.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
