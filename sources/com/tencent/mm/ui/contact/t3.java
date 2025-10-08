package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class t3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ z3 f194241d;

    public t3(z3 z3Var) {
        this.f194241d = z3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        z3 z3Var = this.f194241d;
        z3Var.c();
        z3Var.a();
        return false;
    }
}
