package wt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f416963d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f416963d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f416963d;
        this.f416963d = i16 + 1;
        if (i16 == 0) {
            return vt.h0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
