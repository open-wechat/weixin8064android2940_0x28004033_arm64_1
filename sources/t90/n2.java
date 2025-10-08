package t90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f362544d = 0;

    public n2(o2 o2Var, m2 m2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362544d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f362544d;
        this.f362544d = i16 + 1;
        if (i16 == 0) {
            return p5.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
