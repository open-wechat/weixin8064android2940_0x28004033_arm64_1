package ek1;

import java.util.Iterator;

/* loaded from: classes.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f221863d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f221863d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f221863d;
        this.f221863d = i16 + 1;
        if (i16 == 0) {
            return h0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
