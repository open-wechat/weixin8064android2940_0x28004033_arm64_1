package qt1;

import java.util.Iterator;
import nt1.a0;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f339694d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f339694d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f339694d;
        this.f339694d = i16 + 1;
        if (i16 == 0) {
            return a0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
