package pp2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f329591d = 0;

    public u3(v3 v3Var, t3 t3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f329591d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f329591d;
        this.f329591d = i16 + 1;
        if (i16 == 0) {
            return fp2.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
