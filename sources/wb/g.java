package wb;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class g extends h {

    /* renamed from: e */
    public final /* synthetic */ k f390289e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar) {
        super(kVar);
        this.f390289e = kVar;
    }

    @Override // wb.h
    public final boolean d(Object obj) {
        return this.f390289e.contains(obj);
    }

    @Override // wb.h
    public final boolean e(Object obj) {
        return this.f390289e.remove(obj) != null;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new t(this.f390289e);
    }
}
