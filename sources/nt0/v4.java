package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314506d = 0;

    public v4(w4 w4Var, u4 u4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314506d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314506d;
        this.f314506d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.fts.logic.j3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
