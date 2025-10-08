package oc0;

import java.util.Iterator;
import nc0.z;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f317769d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f317769d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f317769d;
        this.f317769d = i16 + 1;
        if (i16 == 0) {
            return z.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
