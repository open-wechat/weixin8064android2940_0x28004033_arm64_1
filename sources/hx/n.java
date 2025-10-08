package hx;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f265532d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f265532d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f265532d;
        this.f265532d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.game.luggage.jsevent.j.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
