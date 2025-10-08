package fl4;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d */
    public int f231547d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f231547d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f231547d;
        this.f231547d = i16 + 1;
        if (i16 == 0) {
            return ll4.c.INSTANCE;
        }
        if (i16 == 1) {
            return hl4.g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
