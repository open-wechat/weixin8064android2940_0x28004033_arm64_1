package gn;

import java.util.Iterator;

/* loaded from: classes.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f254638d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f254638d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f254638d;
        this.f254638d = i16 + 1;
        if (i16 == 0) {
            return r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
