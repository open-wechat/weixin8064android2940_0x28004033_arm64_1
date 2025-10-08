package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class jb0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb0 f107067d;

    public jb0(pb0 pb0Var) {
        this.f107067d = pb0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pb0 pb0Var = this.f107067d;
        if (pb0Var.f3734d.getVisibility() == 0) {
            pb0Var.K0(8);
        }
        pb0Var.v1().removeMessages(pb0Var.f107819v);
        pb0Var.v1().sendEmptyMessage(pb0Var.f107818u);
    }
}
