package sg;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f355726d = 0;

    public a0(b0 b0Var, z zVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f355726d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f355726d;
        this.f355726d = i16 + 1;
        if (i16 == 0) {
            return gl0.o.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
