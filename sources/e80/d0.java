package e80;

import d80.i2;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class d0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f219643d = 0;

    public d0(e0 e0Var, c0 c0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f219643d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f219643d;
        this.f219643d = i16 + 1;
        if (i16 == 0) {
            return i2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
