package oc0;

import java.util.Iterator;
import nc0.x;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f317766d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f317766d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f317766d;
        this.f317766d = i16 + 1;
        if (i16 == 0) {
            return x.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
