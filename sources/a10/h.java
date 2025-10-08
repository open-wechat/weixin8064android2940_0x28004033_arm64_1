package a10;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f365d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f365d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f365d;
        this.f365d = i16 + 1;
        if (i16 == 0) {
            return t0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
