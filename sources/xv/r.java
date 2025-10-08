package xv;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f427873d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f427873d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f427873d;
        this.f427873d = i16 + 1;
        if (i16 == 0) {
            return wv.m.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
