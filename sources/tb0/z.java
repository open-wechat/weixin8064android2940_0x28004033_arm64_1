package tb0;

import java.util.Iterator;
import sb0.t2;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362997d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362997d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362997d;
        this.f362997d = i16 + 1;
        if (i16 == 0) {
            return t2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
