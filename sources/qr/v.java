package qr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f339183d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f339183d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f339183d;
        this.f339183d = i16 + 1;
        if (i16 == 0) {
            return o30.t.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
