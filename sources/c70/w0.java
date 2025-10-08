package c70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class w0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19912d = 0;

    public w0(x0 x0Var, v0 v0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19912d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19912d;
        this.f19912d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.performance.b2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
