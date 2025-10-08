package tb;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f362902d;

    /* renamed from: e, reason: collision with root package name */
    public Collection f362903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f362904f;

    public d(e eVar) {
        this.f362904f = eVar;
        this.f362902d = eVar.f362905f.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f362902d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f362902d.next();
        this.f362903e = (Collection) entry.getValue();
        Object key = entry.getKey();
        Collection collectionC = this.f362904f.f362906g.c(key, (Collection) entry.getValue());
        int i16 = h0.f362920a;
        return new x(key, collectionC);
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f362902d.remove();
        this.f362904f.f362906g.f362938h -= this.f362903e.size();
        this.f362903e.clear();
    }
}
