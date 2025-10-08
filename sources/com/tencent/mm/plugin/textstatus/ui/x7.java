package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes7.dex */
public final class x7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164439d;

    public x7(TextStatusEditActivity textStatusEditActivity) {
        this.f164439d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f164439d.Z6().requestFocus();
        rd5.u0 u0Var = rd5.t0.f344539d;
        w7 w7Var = new w7(this.f164439d);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(w7Var, 200L, false);
    }
}
