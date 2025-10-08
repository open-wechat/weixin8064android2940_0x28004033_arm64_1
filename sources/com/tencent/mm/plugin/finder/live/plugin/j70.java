package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class j70 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k70 f107055d;

    public j70(k70 k70Var) {
        this.f107055d = k70Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k70 k70Var = this.f107055d;
        k70Var.f107137r.animate().alpha(1.0f).setDuration(500L).start();
        k70Var.f107138s.animate().alpha(1.0f).setDuration(500L).start();
    }
}
