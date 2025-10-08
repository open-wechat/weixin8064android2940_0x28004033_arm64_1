package sb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f354312d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f354312d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f354312d;
        this.f354312d = i16 + 1;
        if (i16 == 0) {
            return f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
