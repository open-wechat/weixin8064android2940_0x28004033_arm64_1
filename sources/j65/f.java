package j65;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes7.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f277697d;

    /* renamed from: e, reason: collision with root package name */
    public final d f277698e;

    /* renamed from: f, reason: collision with root package name */
    public Object f277699f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f277700g;

    public f(Iterator it, d dVar) {
        this.f277697d = it;
        this.f277698e = dVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Object next;
        if (this.f277700g) {
            return true;
        }
        do {
            Iterator it = this.f277697d;
            if (!it.hasNext()) {
                return false;
            }
            next = it.next();
        } while (this.f277698e.b(next));
        this.f277699f = next;
        this.f277700g = true;
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f277700g && !hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.f277699f;
        this.f277699f = null;
        this.f277700g = false;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
