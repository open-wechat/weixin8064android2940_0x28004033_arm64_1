package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes7.dex */
public final class q0 extends androidx.recyclerview.widget.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f181391a;

    public q0(r0 r0Var) {
        this.f181391a = r0Var;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        try {
            this.f181391a.notifyDataSetChanged();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("ChattingHeaderFooterRvAdapter", th6, "onchanged err", new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) {
        try {
            r0 r0Var = this.f181391a;
            r0Var.notifyItemRangeChanged(r0Var.w() + i16, i17);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("ChattingHeaderFooterRvAdapter", th6, "onItemRangeChanged err", new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        try {
            r0 r0Var = this.f181391a;
            r0Var.notifyItemRangeInserted(r0Var.w() + i16, i17);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("ChattingHeaderFooterRvAdapter", th6, "onItemRangeInserted err", new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void f(int i16, int i17, int i18) {
        r0 r0Var = this.f181391a;
        try {
            r0Var.notifyItemMoved(r0Var.w() + i16, r0Var.w() + i17);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("ChattingHeaderFooterRvAdapter", th6, "onItemRangeMoved err", new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        try {
            r0 r0Var = this.f181391a;
            r0Var.notifyItemRangeRemoved(r0Var.w() + i16, i17);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("ChattingHeaderFooterRvAdapter", th6, "onItemRangeRemoved err", new Object[0]);
        }
    }
}
