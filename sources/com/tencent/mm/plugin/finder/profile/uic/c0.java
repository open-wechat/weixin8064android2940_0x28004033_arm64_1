package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i0 f116647d;

    public c0(i0 i0Var) {
        this.f116647d = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0Var = this.f116647d;
        if (i0Var.D3()) {
            i0Var.N3().setVisibility(0);
            i0Var.N3().setOnClickListener(new b0(i0Var));
        } else {
            i0Var.N3().setVisibility(8);
        }
        i0Var.E3();
    }
}
