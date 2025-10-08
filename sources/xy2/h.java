package xy2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f428376d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f428376d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f428376d;
        this.f428376d = i16 + 1;
        if (i16 == 0) {
            return p.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
