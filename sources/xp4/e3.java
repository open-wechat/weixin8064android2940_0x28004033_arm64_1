package xp4;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e3 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f425954d = 0;

    public e3(f3 f3Var, d3 d3Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f425954d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f425954d;
        this.f425954d = i16 + 1;
        if (i16 == 0) {
            return ww.b1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
