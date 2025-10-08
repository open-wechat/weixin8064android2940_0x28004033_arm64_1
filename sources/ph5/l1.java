package ph5;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes8.dex */
public class l1 extends h {

    /* renamed from: e */
    public final List f327415e;

    public l1(List delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f327415e = delegate;
    }

    @Override // ph5.b
    public int d() {
        return this.f327415e.size();
    }

    @Override // java.util.List
    public Object get(int i16) {
        return this.f327415e.get(i0.E(this, i16));
    }

    @Override // ph5.h, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new k1(this, 0);
    }

    @Override // ph5.h, java.util.List
    public ListIterator listIterator() {
        return new k1(this, 0);
    }

    @Override // ph5.h, java.util.List
    public ListIterator listIterator(int i16) {
        return new k1(this, i16);
    }
}
