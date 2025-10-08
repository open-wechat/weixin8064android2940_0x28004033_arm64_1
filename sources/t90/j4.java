package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362515d = 0;

    public j4(k4 k4Var, i4 i4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362515d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362515d;
        this.f362515d = i16 + 1;
        if (i16 == 0) {
            return o6.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
