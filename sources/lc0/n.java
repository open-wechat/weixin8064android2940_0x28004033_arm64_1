package lc0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f297407d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f297407d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f297407d;
        this.f297407d = i16 + 1;
        if (i16 == 0) {
            return kc0.l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
