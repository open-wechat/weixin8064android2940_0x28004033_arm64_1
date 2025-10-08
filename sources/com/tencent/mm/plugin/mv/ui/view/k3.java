package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes12.dex */
public final class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f143069d;

    public k3(l3 l3Var) {
        this.f143069d = l3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l3 l3Var = this.f143069d;
        l3Var.f143076d = 2;
        m3 m3Var = l3Var.f143073a;
        float f16 = ((n3) m3Var).f143092a.f142891f + ((n3) m3Var).f143092a.f142893h;
        ((n3) m3Var).f143092a.f142894i.startScroll(0, 0, (int) f16, 0, (int) ((f16 / l3Var.f143074b) * 1000));
        ((n3) l3Var.f143073a).f143092a.postInvalidate();
    }
}
