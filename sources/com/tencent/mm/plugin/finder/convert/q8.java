package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class q8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98627e;

    public q8(od odVar, c75.s0 s0Var) {
        this.f98626d = odVar;
        this.f98627e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f98627e;
        this.f98626d.i0(s0Var, s0Var.getAdapterPosition(), s0Var.getItemViewType(), 2);
    }
}
