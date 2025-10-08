package b10;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f10885d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f10885d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f10885d;
        this.f10885d = i16 + 1;
        if (i16 == 0) {
            return fr2.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
