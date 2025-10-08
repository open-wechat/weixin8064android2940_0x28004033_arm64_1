package o1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public class c implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public Object f315889d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f315890e;

    /* renamed from: f, reason: collision with root package name */
    public int f315891f;

    public c(Object obj, Map map) {
        o.g(map, "map");
        this.f315889d = obj;
        this.f315890e = map;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f315891f < this.f315890e.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.f315889d;
        this.f315891f++;
        Object obj2 = this.f315890e.get(obj);
        if (obj2 != null) {
            this.f315889d = ((a) obj2).f315884b;
            return obj;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
