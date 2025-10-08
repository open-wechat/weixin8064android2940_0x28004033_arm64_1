package oc0;

import java.util.Iterator;
import nc0.e0;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f317772d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f317772d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f317772d;
        this.f317772d = i16 + 1;
        if (i16 == 0) {
            return e0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
