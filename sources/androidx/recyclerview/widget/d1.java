package androidx.recyclerview.widget;

import cp0.v6;

/* loaded from: classes6.dex */
public abstract class d1 extends z0 {

    /* renamed from: c */
    public final int f7682c;

    /* renamed from: d */
    public final int f7683d;

    public d1(int i16, int i17) {
        this.f7682c = i17;
        this.f7683d = i16;
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView recyclerView, h3 viewHolder) {
        v6 v6Var = (v6) this;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        return z0.g(!((Boolean) v6Var.f205081f.invoke(viewHolder)).booleanValue() ? 0 : v6Var.f7683d, this.f7682c);
    }
}
