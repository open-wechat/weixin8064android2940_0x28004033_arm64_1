package c70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19906d = 0;

    public u(v vVar, t tVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19906d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19906d;
        this.f19906d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.performance.r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
