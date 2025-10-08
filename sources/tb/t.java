package tb;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class t extends AbstractCollection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f362939d;

    public t(u uVar) {
        this.f362939d = uVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        ((r) this.f362939d).b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        Iterator it = ((e0) this.f362939d.a()).values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        r rVar = (r) this.f362939d;
        rVar.getClass();
        return new b(rVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return ((r) this.f362939d).f362938h;
    }
}
