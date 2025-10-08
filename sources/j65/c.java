package j65;

import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes10.dex */
public class c implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f277690d;

    /* renamed from: e, reason: collision with root package name */
    public final a f277691e;

    /* renamed from: f, reason: collision with root package name */
    public Iterator f277692f = Collections.emptyList().iterator();

    /* renamed from: g, reason: collision with root package name */
    public Object f277693g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f277694h;

    public c(Iterator it, a aVar) {
        this.f277690d = it;
        this.f277691e = aVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f277694h) {
            return true;
        }
        if (this.f277692f == null) {
            return false;
        }
        while (!this.f277692f.hasNext()) {
            this.f277693g = null;
            this.f277692f = null;
            Iterator it = this.f277690d;
            if (!it.hasNext()) {
                return false;
            }
            Iterable iterableA = this.f277691e.a(it.next());
            this.f277692f = iterableA != null ? iterableA.iterator() : Collections.emptyList().iterator();
        }
        this.f277693g = this.f277692f.next();
        this.f277694h = true;
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f277694h && !hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.f277693g;
        this.f277693g = null;
        this.f277694h = false;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
