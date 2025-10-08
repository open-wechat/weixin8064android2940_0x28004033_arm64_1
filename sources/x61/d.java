package x61;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d */
    public int f420927d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f420927d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f420927d;
        this.f420927d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.appbrand.luggage.customize.v.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.plugin.appbrand.luggage.customize.s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
