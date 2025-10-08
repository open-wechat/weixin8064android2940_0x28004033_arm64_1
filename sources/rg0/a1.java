package rg0;

import java.util.Iterator;

/* loaded from: classes.dex */
public class a1 implements Iterator {

    /* renamed from: d */
    public int f345449d = 0;

    public a1(b1 b1Var, z0 z0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f345449d < 12;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f345449d;
        this.f345449d = i16 + 1;
        switch (i16) {
            case 0:
                return oz.h.INSTANCE;
            case 1:
                return com.tencent.mm.feature.emoji.w1.INSTANCE;
            case 2:
                return db0.m.INSTANCE;
            case 3:
                return ee3.m.INSTANCE;
            case 4:
                return qh3.g.INSTANCE;
            case 5:
                return fu.h.INSTANCE;
            case 6:
                return r10.j.INSTANCE;
            case 7:
                return qt0.q1.INSTANCE;
            case 8:
                return lh3.n.INSTANCE;
            case 9:
                return jp3.q0.INSTANCE;
            case 10:
                return ia0.r1.INSTANCE;
            case 11:
                return zr.f.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 12");
        }
    }
}
