package l44;

import av2.p0;
import com.tencent.mm.plugin.appbrand.app.u9;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d */
    public int f295766d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f295766d < 5;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f295766d;
        this.f295766d = i16 + 1;
        if (i16 == 0) {
            return us1.h.INSTANCE;
        }
        if (i16 == 1) {
            return z70.t.INSTANCE;
        }
        if (i16 == 2) {
            return p0.INSTANCE;
        }
        if (i16 == 3) {
            return u9.INSTANCE;
        }
        if (i16 == 4) {
            return uh4.l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 5");
    }
}
