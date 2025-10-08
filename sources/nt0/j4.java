package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314286d = 0;

    public j4(k4 k4Var, i4 i4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314286d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314286d;
        this.f314286d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.modelavatar.d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
