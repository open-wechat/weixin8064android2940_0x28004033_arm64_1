package vt2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f386065d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f386065d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f386065d;
        this.f386065d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.game.a1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
