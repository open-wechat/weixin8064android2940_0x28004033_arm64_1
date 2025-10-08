package av2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f9619d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9619d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f9619d;
        this.f9619d = i16 + 1;
        if (i16 == 0) {
            return j0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
