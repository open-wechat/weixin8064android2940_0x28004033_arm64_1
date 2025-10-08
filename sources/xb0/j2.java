package xb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f422082d = 0;

    public j2(k2 k2Var, i2 i2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f422082d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f422082d;
        this.f422082d = i16 + 1;
        if (i16 == 0) {
            return i4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
