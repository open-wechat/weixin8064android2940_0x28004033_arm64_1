package dq;

import androidx.recyclerview.widget.o1;

/* loaded from: classes10.dex */
public final class k implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f215368a;

    public k(o oVar) {
        this.f215368a = oVar;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        ((m0) this.f215368a.f215376b).f215372a.notifyItemRangeChanged(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        ((m0) this.f215368a.f215376b).f215372a.notifyItemRangeInserted(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        ((m0) this.f215368a.f215376b).f215372a.notifyItemRangeRemoved(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
    }
}
