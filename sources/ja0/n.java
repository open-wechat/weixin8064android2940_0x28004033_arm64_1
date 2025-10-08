package ja0;

import ia0.a1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f278775d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f278775d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f278775d;
        this.f278775d = i16 + 1;
        if (i16 == 0) {
            return a1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
