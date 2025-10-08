package dz0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f217330d = 0;

    public q0(r0 r0Var, p0 p0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f217330d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f217330d;
        this.f217330d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.finder.assist.k0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
