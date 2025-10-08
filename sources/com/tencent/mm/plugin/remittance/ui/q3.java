package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class q3 implements qf4.p {

    /* renamed from: a */
    public final /* synthetic */ r3 f148593a;

    public q3(r3 r3Var) {
        this.f148593a = r3Var;
    }

    @Override // qf4.p
    public boolean run(int i16, int i17, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "resultCode :%s", Integer.valueOf(i16));
        r3 r3Var = this.f148593a;
        if (i16 == 2) {
            r3Var.f148615d.Q6();
            return true;
        }
        if (i16 == 0 && z16) {
            r3Var.f148615d.Q6();
        }
        return true;
    }
}
