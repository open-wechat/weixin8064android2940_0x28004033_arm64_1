package r7;

import java.util.Iterator;

/* loaded from: classes14.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Iterator f342898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Iterator f342899e;

    public f(i iVar, Iterator it, Iterator it5) {
        this.f342898d = it;
        this.f342899e = it5;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f342898d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return new h((String) this.f342898d.next(), (l) this.f342899e.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
