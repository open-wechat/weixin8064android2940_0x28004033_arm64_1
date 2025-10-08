package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class u3 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ z3 f194255d;

    public u3(z3 z3Var) {
        this.f194255d = z3Var;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        z3 z3Var = this.f194255d;
        if (!z3Var.f194324h.e()) {
            z3Var.f194324h.d();
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = z3Var.f194324h;
        long j16 = z3Var.f194326m ? 500L : 1000L;
        e4Var.c(j16, j16);
    }
}
