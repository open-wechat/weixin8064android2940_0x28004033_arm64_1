package p53;

import b50.v1;
import ca1.y1;
import java.util.Iterator;

/* loaded from: classes.dex */
public class w implements Iterator {

    /* renamed from: d */
    public int f324467d = 0;

    public w(x xVar, v vVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f324467d < 12;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f324467d;
        this.f324467d = i16 + 1;
        switch (i16) {
            case 0:
                return b50.s1.INSTANCE;
            case 1:
                return b50.d1.INSTANCE;
            case 2:
                return y1.INSTANCE;
            case 3:
                return v1.INSTANCE;
            case 4:
                return b50.g1.INSTANCE;
            case 5:
                return b50.a1.INSTANCE;
            case 6:
                return b50.j1.INSTANCE;
            case 7:
                return b50.u0.INSTANCE;
            case 8:
                return b50.x0.INSTANCE;
            case 9:
                return b50.y1.INSTANCE;
            case 10:
                return b50.p1.INSTANCE;
            case 11:
                return b50.m1.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 12");
        }
    }
}
