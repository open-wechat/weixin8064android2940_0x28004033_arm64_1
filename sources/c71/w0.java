package c71;

import com.tencent.mm.plugin.appbrand.app.da;
import com.tencent.mm.plugin.appbrand.app.fa;
import com.tencent.mm.plugin.appbrand.app.ha;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class w0 implements Iterator {

    /* renamed from: d */
    public int f19983d = 0;

    public w0(x0 x0Var, v0 v0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19983d < 3;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19983d;
        this.f19983d = i16 + 1;
        if (i16 == 0) {
            return fa.INSTANCE;
        }
        if (i16 == 1) {
            return ha.INSTANCE;
        }
        if (i16 == 2) {
            return da.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 3");
    }
}
