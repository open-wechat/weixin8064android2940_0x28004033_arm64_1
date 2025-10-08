package sv;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class t implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f359301d = 0;

    public t(u uVar, s sVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f359301d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f359301d;
        this.f359301d = i16 + 1;
        if (i16 == 0) {
            return i.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
