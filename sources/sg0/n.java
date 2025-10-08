package sg0;

import com.tencent.mm.feature.app.extension.s0;
import java.util.Iterator;
import t74.c0;
import zb0.b2;
import zr.l5;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d */
    public int f355788d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f355788d < 7;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f355788d;
        this.f355788d = i16 + 1;
        switch (i16) {
            case 0:
                return c50.r.INSTANCE;
            case 1:
                return c0.INSTANCE;
            case 2:
                return s0.INSTANCE;
            case 3:
                return com.tencent.mm.plugin.appbrand.networking.l.INSTANCE;
            case 4:
                return b2.INSTANCE;
            case 5:
                return l5.INSTANCE;
            case 6:
                return kn3.n.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 7");
        }
    }
}
