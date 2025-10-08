package u50;

import com.tencent.mm.plugin.ting.uic.k;
import com.tencent.mm.plugin.ting.uic.o0;
import ev2.u;
import gz1.e0;
import gz1.z;
import java.util.Iterator;
import ml4.g0;
import qi4.i;
import ya0.v;

/* loaded from: classes.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f369987d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f369987d < 8;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f369987d;
        this.f369987d = i16 + 1;
        switch (i16) {
            case 0:
                return z.INSTANCE;
            case 1:
                return u.INSTANCE;
            case 2:
                return o0.INSTANCE;
            case 3:
                return i.INSTANCE;
            case 4:
                return k.INSTANCE;
            case 5:
                return g0.INSTANCE;
            case 6:
                return v.INSTANCE;
            case 7:
                return e0.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 8");
        }
    }
}
