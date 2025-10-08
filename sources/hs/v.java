package hs;

import java.util.Iterator;
import ww.h1;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f264655d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f264655d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f264655d;
        this.f264655d = i16 + 1;
        if (i16 == 0) {
            return h1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
