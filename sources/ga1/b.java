package ga1;

import com.tencent.mm.plugin.appbrand.skyline.nativeview.u0;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f236949d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f236949d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f236949d;
        this.f236949d = i16 + 1;
        if (i16 == 0) {
            return u0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
