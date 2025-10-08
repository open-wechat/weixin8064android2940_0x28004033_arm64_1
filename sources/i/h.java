package i;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f265972d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f265972d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f265972d;
        this.f265972d = i16 + 1;
        if (i16 == 0) {
            return k.e.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
