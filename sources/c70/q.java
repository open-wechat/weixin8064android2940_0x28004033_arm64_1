package c70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19870d = 0;

    public q(r rVar, p pVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19870d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19870d;
        this.f19870d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.performance.r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
