package com.tencent.mm.plugin.ringtone.uic;

/* loaded from: classes9.dex */
public final class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f149112d;

    public l1(x1 x1Var) {
        this.f149112d = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x1 x1Var = this.f149112d;
        jm3.d dVar = x1Var.f149207d;
        if (dVar != null) {
            dVar.b(x1Var.f149208e);
        }
    }
}
