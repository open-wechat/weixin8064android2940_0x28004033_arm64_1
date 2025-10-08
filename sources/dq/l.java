package dq;

import androidx.recyclerview.widget.o1;

/* loaded from: classes10.dex */
public final class l implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f215369a;

    public l(o oVar) {
        this.f215369a = oVar;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        ((m0) this.f215369a.f215376b).f215373b.notifyItemRangeChanged(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        ((m0) this.f215369a.f215376b).f215373b.notifyItemRangeInserted(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        ((m0) this.f215369a.f215376b).f215373b.notifyItemRangeRemoved(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
    }
}
