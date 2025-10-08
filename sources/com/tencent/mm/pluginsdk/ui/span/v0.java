package com.tencent.mm.pluginsdk.ui.span;

/* loaded from: classes4.dex */
public class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w0 f180824d;

    public v0(w0 w0Var, t0 t0Var) {
        this.f180824d = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = w0.f180826y;
        w0 w0Var = this.f180824d;
        if (w0Var.f180831g != null) {
            w0Var.f180843v.postDelayed(w0Var.f180845x, w0.f180827z - i16);
        }
    }
}
