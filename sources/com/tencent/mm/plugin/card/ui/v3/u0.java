package com.tencent.mm.plugin.card.ui.v3;

/* loaded from: classes4.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f90000d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f90001e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f90002f;

    public u0(VipCardListUI vipCardListUI, c75.s0 s0Var, di5.a aVar) {
        this.f90000d = vipCardListUI;
        this.f90001e = s0Var;
        this.f90002f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f90001e;
        int height = s0Var.itemView.getHeight();
        VipCardListUI vipCardListUI = this.f90000d;
        vipCardListUI.P = height;
        vipCardListUI.Q = s0Var.itemView.getWidth();
        this.f90002f.invoke();
    }
}
