package tb;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes11.dex */
public final class n extends l implements ListIterator {

    /* renamed from: g */
    public final /* synthetic */ o f362933g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(oVar);
        this.f362933g = oVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        o oVar = this.f362933g;
        boolean zIsEmpty = oVar.isEmpty();
        b().add(obj);
        oVar.f362934i.f362938h++;
        if (zIsEmpty) {
            oVar.d();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.f362924d;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, int i16) {
        super(oVar, ((List) oVar.f362929e).listIterator(i16));
        this.f362933g = oVar;
    }
}
