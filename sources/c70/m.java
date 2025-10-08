package c70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19857d = 0;

    public m(n nVar, l lVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19857d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19857d;
        this.f19857d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.performance.r.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
