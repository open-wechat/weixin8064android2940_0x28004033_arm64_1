package gz1;

import java.util.Iterator;

/* loaded from: classes.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f257129d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f257129d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f257129d;
        this.f257129d = i16 + 1;
        if (i16 == 0) {
            return z.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
