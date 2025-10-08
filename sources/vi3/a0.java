package vi3;

/* loaded from: classes3.dex */
public final class a0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f382468d;

    public a0(i0 i0Var) {
        this.f382468d = i0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        i0 i0Var = this.f382468d;
        Integer numC3 = i0Var.f382559d.C3(9);
        if (numC3 != null) {
            int iIntValue = numC3.intValue();
            androidx.recyclerview.widget.c2 adapter = i0Var.a().getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<androidx.recyclerview.widget.RecyclerView.ViewHolder>");
            adapter.notifyItemChanged(iIntValue);
        }
    }
}
