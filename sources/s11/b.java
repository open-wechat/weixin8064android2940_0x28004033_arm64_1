package s11;

import com.tencent.mm.plugin.appbrand.appstorage.l3;
import com.tencent.mm.plugin.appbrand.appstorage.w0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f351430d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f351430d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f351430d;
        this.f351430d = i16 + 1;
        if (i16 == 0) {
            return w0.INSTANCE;
        }
        if (i16 == 1) {
            return l3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
