package sb5;

import java.util.Iterator;
import v52.w4;

/* loaded from: classes5.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f354653d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f354653d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f354653d;
        this.f354653d = i16 + 1;
        if (i16 == 0) {
            return w4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
