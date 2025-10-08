package vt0;

import ca1.r1;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class a0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f385963d = 0;

    public a0(b0 b0Var, z zVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f385963d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f385963d;
        this.f385963d = i16 + 1;
        if (i16 == 0) {
            return r1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
