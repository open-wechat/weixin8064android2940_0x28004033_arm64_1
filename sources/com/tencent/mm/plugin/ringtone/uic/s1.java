package com.tencent.mm.plugin.ringtone.uic;

/* loaded from: classes9.dex */
public final class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xl3.e f149151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f149152e;

    public s1(xl3.e eVar, x1 x1Var) {
        this.f149151d = eVar;
        this.f149152e = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f149151d.f424708a == nt0.w1.s().hashCode()) {
            x1 x1Var = this.f149152e;
            x1Var.f149208e = true;
            jm3.d dVar = x1Var.f149207d;
            if (dVar != null) {
                dVar.b(true);
            }
        }
    }
}
