package vz1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class c0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f387294d = 0;

    public c0(d0 d0Var, b0 b0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387294d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387294d;
        this.f387294d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.pluginsdk.model.u1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
