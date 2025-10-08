package ss2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f358679d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f358679d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f358679d;
        this.f358679d = i16 + 1;
        if (i16 == 0) {
            return h2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
