package uz2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f377102d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f377102d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f377102d;
        this.f377102d = i16 + 1;
        if (i16 == 0) {
            return q0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
