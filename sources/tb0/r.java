package tb0;

import java.util.Iterator;
import sb0.b2;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362991d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362991d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362991d;
        this.f362991d = i16 + 1;
        if (i16 == 0) {
            return b2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
