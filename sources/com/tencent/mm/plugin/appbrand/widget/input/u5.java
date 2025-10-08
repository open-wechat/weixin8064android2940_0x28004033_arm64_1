package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public final class u5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f86428d;

    /* renamed from: e */
    public final /* synthetic */ v5 f86429e;

    public u5(int i16, v5 v5Var) {
        this.f86428d = i16;
        this.f86429e = v5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v5 v5Var = this.f86429e;
        int i16 = this.f86428d;
        if (i16 > 0 && i16 != v5Var.f86442d.b()) {
            v5Var.f86442d.d(i16);
        }
        if (i16 > 0 && !v5Var.f86444f) {
            v5Var.f86442d.a(true);
            v5Var.f86444f = true;
        }
        v5Var.f86443e = null;
    }
}
