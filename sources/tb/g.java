package tb;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class g implements Iterator {

    /* renamed from: d */
    public Map.Entry f362915d;

    /* renamed from: e */
    public final /* synthetic */ Iterator f362916e;

    /* renamed from: f */
    public final /* synthetic */ h f362917f;

    public g(h hVar, Iterator it) {
        this.f362917f = hVar;
        this.f362916e = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f362916e.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f362916e.next();
        this.f362915d = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Map.Entry entry = this.f362915d;
        if (!(entry != null)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        Collection collection = (Collection) entry.getValue();
        this.f362916e.remove();
        this.f362917f.f362919e.f362938h -= collection.size();
        collection.clear();
    }
}
