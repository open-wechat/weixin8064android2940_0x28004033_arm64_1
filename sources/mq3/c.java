package mq3;

import bl2.j;
import com.tencent.mm.plugin.appbrand.vf;
import com.tencent.mm.plugin.appbrand.xf;
import com.tencent.mm.plugin.webview.model.d0;
import com.tencent.mm.plugin.webview.model.r4;
import java.util.Iterator;

/* loaded from: classes.dex */
public class c implements Iterator {

    /* renamed from: d */
    public int f306247d = 0;

    public c(d dVar, b bVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f306247d < 5;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f306247d;
        this.f306247d = i16 + 1;
        if (i16 == 0) {
            return r4.INSTANCE;
        }
        if (i16 == 1) {
            return d0.INSTANCE;
        }
        if (i16 == 2) {
            return j.INSTANCE;
        }
        if (i16 == 3) {
            return xf.INSTANCE;
        }
        if (i16 == 4) {
            return vf.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 5");
    }
}
