package q90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f333849d = 0;

    public w0(x0 x0Var, v0 v0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f333849d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f333849d;
        this.f333849d = i16 + 1;
        if (i16 == 0) {
            return w3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
