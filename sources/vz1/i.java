package vz1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f387342d = 0;

    public i(j jVar, h hVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387342d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387342d;
        this.f387342d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.pluginsdk.model.p1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
