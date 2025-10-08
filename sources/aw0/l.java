package aw0;

import java.util.Iterator;

/* loaded from: classes.dex */
public class l implements Iterator {

    /* renamed from: d */
    public int f9806d = 0;

    public l(m mVar, k kVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9806d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f9806d;
        this.f9806d = i16 + 1;
        if (i16 == 0) {
            return v63.c0.INSTANCE;
        }
        if (i16 == 1) {
            return q2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
