package vt2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f386122d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f386122d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f386122d;
        this.f386122d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.game.o1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
