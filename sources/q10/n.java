package q10;

import java.util.Iterator;
import o10.e0;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f332175d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f332175d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f332175d;
        this.f332175d = i16 + 1;
        if (i16 == 0) {
            return e0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
