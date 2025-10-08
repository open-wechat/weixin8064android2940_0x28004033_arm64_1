package tb;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f362909d;

    /* renamed from: e, reason: collision with root package name */
    public Object f362910e = null;

    /* renamed from: f, reason: collision with root package name */
    public Collection f362911f = null;

    /* renamed from: g, reason: collision with root package name */
    public Iterator f362912g = a0.f362899a;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f362913h;

    public f(r rVar) {
        this.f362913h = rVar;
        this.f362909d = rVar.f362937g.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f362909d.hasNext() || this.f362912g.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f362912g.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f362909d.next();
            this.f362910e = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f362911f = collection;
            this.f362912g = collection.iterator();
        }
        return this.f362912g.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f362912g.remove();
        if (this.f362911f.isEmpty()) {
            this.f362909d.remove();
        }
        r rVar = this.f362913h;
        rVar.f362938h--;
    }
}
