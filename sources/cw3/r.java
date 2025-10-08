package cw3;

import java.util.Iterator;
import pq3.p4;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f206614d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f206614d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f206614d;
        this.f206614d = i16 + 1;
        if (i16 == 0) {
            return p4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
