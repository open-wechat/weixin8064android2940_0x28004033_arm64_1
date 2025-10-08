package tb0;

import java.util.Iterator;
import sb0.b3;

/* loaded from: classes5.dex */
public class h0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362964d = 0;

    public h0(i0 i0Var, g0 g0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362964d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362964d;
        this.f362964d = i16 + 1;
        if (i16 == 0) {
            return b3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
