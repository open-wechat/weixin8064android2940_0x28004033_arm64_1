package p53;

import a50.a2;
import a50.w1;
import ca1.c2;
import java.util.Iterator;

/* loaded from: classes.dex */
public class a0 implements Iterator {

    /* renamed from: d */
    public int f324424d = 0;

    public a0(b0 b0Var, z zVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f324424d < 13;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f324424d;
        this.f324424d = i16 + 1;
        switch (i16) {
            case 0:
                return a50.y0.INSTANCE;
            case 1:
                return vz0.v.INSTANCE;
            case 2:
                return c2.INSTANCE;
            case 3:
                return jm.c.INSTANCE;
            case 4:
                return w1.INSTANCE;
            case 5:
                return u70.a0.INSTANCE;
            case 6:
                return a50.t1.INSTANCE;
            case 7:
                return u70.v.INSTANCE;
            case 8:
                return gn.r.INSTANCE;
            case 9:
                return a2.INSTANCE;
            case 10:
                return h43.x.INSTANCE;
            case 11:
                return a50.l1.INSTANCE;
            case 12:
                return a50.p1.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 13");
        }
    }
}
