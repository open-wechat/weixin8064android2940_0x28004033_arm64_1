package v80;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f380174d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f380174d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f380174d;
        this.f380174d = i16 + 1;
        if (i16 == 0) {
            return a2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
