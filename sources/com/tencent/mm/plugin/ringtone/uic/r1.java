package com.tencent.mm.plugin.ringtone.uic;

/* loaded from: classes9.dex */
public final class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f149137d;

    public r1(x1 x1Var) {
        this.f149137d = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x1 x1Var = this.f149137d;
        x1Var.f149208e = false;
        jm3.d dVar = x1Var.f149207d;
        if (dVar != null) {
            dVar.b(false);
        }
    }
}
