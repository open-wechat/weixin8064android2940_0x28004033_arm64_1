package r40;

import java.util.Iterator;
import q40.c1;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f341912d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f341912d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f341912d;
        this.f341912d = i16 + 1;
        if (i16 == 0) {
            return c1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
