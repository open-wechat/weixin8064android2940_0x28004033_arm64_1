package ds2;

import b45.h0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f215813d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f215813d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f215813d;
        this.f215813d = i16 + 1;
        if (i16 == 0) {
            return h0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
