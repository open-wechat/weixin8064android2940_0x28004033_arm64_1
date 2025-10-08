package c70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19853d = 0;

    public k0(l0 l0Var, j0 j0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19853d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19853d;
        this.f19853d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.performance.s1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
