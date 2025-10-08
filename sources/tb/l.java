package tb;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class l implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f362924d;

    /* renamed from: e, reason: collision with root package name */
    public final Collection f362925e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f362926f;

    public l(m mVar) {
        this.f362926f = mVar;
        Collection collection = mVar.f362929e;
        this.f362925e = collection;
        r rVar = mVar.f362932h;
        this.f362924d = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public final void a() {
        m mVar = this.f362926f;
        mVar.e();
        if (mVar.f362929e != this.f362925e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        a();
        return this.f362924d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        a();
        return this.f362924d.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f362924d.remove();
        m mVar = this.f362926f;
        r rVar = mVar.f362932h;
        rVar.f362938h--;
        mVar.g();
    }

    public l(m mVar, Iterator it) {
        this.f362926f = mVar;
        this.f362925e = mVar.f362929e;
        this.f362924d = it;
    }
}
