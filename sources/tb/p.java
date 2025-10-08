package tb;

import java.util.Collection;
import java.util.Set;

/* loaded from: classes11.dex */
public final class p extends m implements Set {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f362935i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, Object obj, Set set) {
        super(rVar, obj, set, null);
        this.f362935i = rVar;
    }

    @Override // tb.m, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zA = sb.b.a((Set) this.f362929e, collection);
        if (zA) {
            this.f362935i.f362938h += this.f362929e.size() - size;
            g();
        }
        return zA;
    }
}
