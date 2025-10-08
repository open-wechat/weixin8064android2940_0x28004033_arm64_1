package vr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f385577d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f385577d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f385577d;
        this.f385577d = i16 + 1;
        if (i16 == 0) {
            return ur.e.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
