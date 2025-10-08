package tb;

import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class l0 implements Iterator {

    /* renamed from: d */
    public final Iterator f362927d;

    public l0(Iterator it) {
        it.getClass();
        this.f362927d = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f362927d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((z) this).f362947e.apply(this.f362927d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f362927d.remove();
    }
}
