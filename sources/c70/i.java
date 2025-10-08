package c70;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f19845d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19845d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f19845d;
        this.f19845d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.performance.adpf.t0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
