package androidx.recyclerview.widget;

/* loaded from: classes10.dex */
public final class d implements o1 {

    /* renamed from: a, reason: collision with root package name */
    public final c2 f7681a;

    public d(c2 c2Var) {
        this.f7681a = c2Var;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        this.f7681a.notifyItemRangeChanged(i16, i17, obj);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        this.f7681a.notifyItemRangeInserted(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        this.f7681a.notifyItemRangeRemoved(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        this.f7681a.notifyItemMoved(i16, i17);
    }
}
