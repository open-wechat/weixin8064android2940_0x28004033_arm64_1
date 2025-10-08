package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class vo implements s65.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f128127d;

    public vo(FinderImmersiveImageUIC finderImmersiveImageUIC) {
        this.f128127d = finderImmersiveImageUIC;
    }

    @Override // s65.m1
    public void onChanged() {
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f128127d;
        if (i16 == 0 && (!finderImmersiveImageUIC.f125566f.getDataList().isEmpty())) {
            c75.s0 s0Var = finderImmersiveImageUIC.f125573p;
            if (s0Var == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            s0Var.f20435i = ph5.n0.V(finderImmersiveImageUIC.f125566f.getDataList());
        }
        androidx.recyclerview.widget.c2 adapter = finderImmersiveImageUIC.D3().getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(i16, Integer.valueOf(i17));
        }
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f128127d;
        if (i16 == 0 && (!finderImmersiveImageUIC.f125566f.getDataList().isEmpty())) {
            c75.s0 s0Var = finderImmersiveImageUIC.f125573p;
            if (s0Var != null) {
                s0Var.f20435i = ph5.n0.V(finderImmersiveImageUIC.f125566f.getDataList());
            } else {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
        }
        androidx.recyclerview.widget.c2 adapter = finderImmersiveImageUIC.D3().getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(i16, i17, obj);
        }
    }
}
