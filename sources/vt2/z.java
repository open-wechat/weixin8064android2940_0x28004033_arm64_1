package vt2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f386127d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f386127d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f386127d;
        this.f386127d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.game.r1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
