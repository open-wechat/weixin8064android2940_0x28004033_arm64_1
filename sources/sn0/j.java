package sn0;

import java.util.Iterator;
import ww.k1;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f357606d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f357606d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f357606d;
        this.f357606d = i16 + 1;
        if (i16 == 0) {
            return k1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
