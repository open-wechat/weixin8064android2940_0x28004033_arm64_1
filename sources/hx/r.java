package hx;

import java.util.Iterator;

/* loaded from: classes.dex */
public class r implements Iterator {

    /* renamed from: d */
    public int f265538d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f265538d < 4;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f265538d;
        this.f265538d = i16 + 1;
        if (i16 == 0) {
            return av2.h0.INSTANCE;
        }
        if (i16 == 1) {
            return us1.b.INSTANCE;
        }
        if (i16 == 2) {
            return com.tencent.mm.plugin.game.luggage.jsevent.l.INSTANCE;
        }
        if (i16 == 3) {
            return us1.k0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 4");
    }
}
