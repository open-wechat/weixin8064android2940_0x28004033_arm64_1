package qp4;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class l implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f338812d = 0;

    public l(m mVar, k kVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f338812d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f338812d;
        this.f338812d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.plugin.subapp.jdbiz.s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
