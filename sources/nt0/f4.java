package nt0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f4 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f314218d = 0;

    public f4(g4 g4Var, e4 e4Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f314218d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f314218d;
        this.f314218d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.pluginsdk.model.app.j0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
