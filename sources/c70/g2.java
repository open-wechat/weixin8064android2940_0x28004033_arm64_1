package c70;

import fl0.b5;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class g2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19844d = 0;

    public g2(h2 h2Var, f2 f2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19844d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19844d;
        this.f19844d = i16 + 1;
        if (i16 == 0) {
            return b5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
