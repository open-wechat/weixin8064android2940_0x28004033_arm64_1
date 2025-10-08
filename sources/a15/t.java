package a15;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f659d = 0;

    public t(u uVar, s sVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f659d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f659d;
        this.f659d = i16 + 1;
        if (i16 == 0) {
            return d0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
