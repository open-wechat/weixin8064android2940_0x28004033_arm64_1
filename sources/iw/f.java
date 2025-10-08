package iw;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f273136d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f273136d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f273136d;
        this.f273136d = i16 + 1;
        if (i16 == 0) {
            return k05.e.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
