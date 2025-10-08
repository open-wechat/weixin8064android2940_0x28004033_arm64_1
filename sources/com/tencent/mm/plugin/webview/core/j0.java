package com.tencent.mm.plugin.webview.core;

/* loaded from: classes6.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171825d;

    public j0(q0 q0Var) {
        this.f171825d = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f171825d;
        int i16 = q0Var.f171907n0;
        String strA0 = q0Var.a0();
        if (strA0 == null) {
            strA0 = "";
        }
        q0Var.K(i16, strA0);
    }
}
