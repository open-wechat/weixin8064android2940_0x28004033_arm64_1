package x90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f421557d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f421557d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f421557d;
        this.f421557d = i16 + 1;
        if (i16 == 0) {
            return w90.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
