package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class k30 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v30 f112290d;

    /* renamed from: e */
    public final /* synthetic */ long f112291e;

    public k30(v30 v30Var, long j16) {
        this.f112290d = v30Var;
        this.f112291e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zA1 = k4Var.A1();
        long j16 = this.f112291e;
        v30 v30Var = this.f112290d;
        if (!zA1 && v30Var.E && j16 == 0) {
            return;
        }
        v30Var.f113382x.setText(j16 > 0 ? k4Var.T(j16, 4) : "");
        v30Var.C.setTextSize(0, v30Var.f113382x.getTextSize());
    }
}
