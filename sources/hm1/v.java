package hm1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f263340d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f263340d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f263340d;
        this.f263340d = i16 + 1;
        if (i16 == 0) {
            return a0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
