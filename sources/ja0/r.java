package ja0;

import ia0.c1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f278778d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f278778d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f278778d;
        this.f278778d = i16 + 1;
        if (i16 == 0) {
            return c1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
