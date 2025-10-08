package cw3;

import java.util.Iterator;
import pq3.w4;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f206617d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f206617d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f206617d;
        this.f206617d = i16 + 1;
        if (i16 == 0) {
            return w4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
