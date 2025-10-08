package go3;

import java.util.Iterator;

/* loaded from: classes.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f254913d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f254913d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f254913d;
        this.f254913d = i16 + 1;
        if (i16 == 0) {
            return r2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
