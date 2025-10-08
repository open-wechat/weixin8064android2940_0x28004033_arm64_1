package vz1;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class m implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f387381d = 0;

    public m(n nVar, l lVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f387381d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f387381d;
        this.f387381d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.pluginsdk.model.s1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
