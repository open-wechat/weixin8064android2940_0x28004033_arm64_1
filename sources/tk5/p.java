package tk5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes14.dex */
public abstract class p implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public boolean f365340d;

    public p(m mVar) {
    }

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f365340d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f365340d) {
            throw new NoSuchElementException();
        }
        this.f365340d = true;
        a();
        return ((o) this).f365339f.f365342e;
    }
}
