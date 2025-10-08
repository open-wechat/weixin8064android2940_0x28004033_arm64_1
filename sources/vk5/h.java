package vk5;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public final class h implements Iterator, ei5.a {

    /* renamed from: d */
    public final Iterator f384127d;

    /* renamed from: e */
    public Iterator f384128e;

    /* renamed from: f */
    public int f384129f;

    /* renamed from: g */
    public final /* synthetic */ i f384130g;

    public h(i iVar) {
        this.f384130g = iVar;
        this.f384127d = iVar.f384133a.iterator();
    }

    public final boolean b() {
        Iterator it;
        Iterator it5 = this.f384128e;
        if (it5 != null && it5.hasNext()) {
            this.f384129f = 1;
            return true;
        }
        do {
            Iterator it6 = this.f384127d;
            if (!it6.hasNext()) {
                this.f384129f = 2;
                this.f384128e = null;
                return false;
            }
            Object next = it6.next();
            i iVar = this.f384130g;
            it = (Iterator) iVar.f384135c.invoke(iVar.f384134b.invoke(next));
        } while (!it.hasNext());
        this.f384128e = it;
        this.f384129f = 1;
        return true;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i16 = this.f384129f;
        if (i16 == 1) {
            return true;
        }
        if (i16 == 2) {
            return false;
        }
        return b();
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f384129f;
        if (i16 == 2) {
            throw new NoSuchElementException();
        }
        if (i16 == 0 && !b()) {
            throw new NoSuchElementException();
        }
        this.f384129f = 0;
        Iterator it = this.f384128e;
        kotlin.jvm.internal.o.d(it);
        return it.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
