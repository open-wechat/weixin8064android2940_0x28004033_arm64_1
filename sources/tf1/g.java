package tf1;

import b90.e1;
import com.tencent.mm.plugin.appbrand.app.w9;
import java.util.Iterator;
import ld3.t;
import st0.f0;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d */
    public int f364187d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f364187d < 8;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f364187d;
        this.f364187d = i16 + 1;
        switch (i16) {
            case 0:
                return ln1.h.INSTANCE;
            case 1:
                return h14.h.INSTANCE;
            case 2:
                return t.INSTANCE;
            case 3:
                return e1.INSTANCE;
            case 4:
                return com.tencent.mm.feature.app.extension.e1.INSTANCE;
            case 5:
                return tl1.l.INSTANCE;
            case 6:
                return f0.INSTANCE;
            case 7:
                return w9.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 8");
        }
    }
}
