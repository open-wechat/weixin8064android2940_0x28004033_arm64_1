package kk2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f290860d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f290860d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f290860d;
        this.f290860d = i16 + 1;
        if (i16 == 0) {
            return b0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
