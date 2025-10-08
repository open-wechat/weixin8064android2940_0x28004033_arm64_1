package be1;

import com.tencent.mm.plugin.appbrand.luggage.customize.x;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f14695d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f14695d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f14695d;
        this.f14695d = i16 + 1;
        if (i16 == 0) {
            return x.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
