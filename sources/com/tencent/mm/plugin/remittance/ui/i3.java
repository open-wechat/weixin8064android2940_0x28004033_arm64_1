package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class i3 implements qf4.p {

    /* renamed from: a */
    public final /* synthetic */ j3 f148444a;

    public i3(j3 j3Var) {
        this.f148444a = j3Var;
    }

    @Override // qf4.p
    public boolean run(int i16, int i17, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "resultCode :%s", Integer.valueOf(i16));
        j3 j3Var = this.f148444a;
        if (i16 == 2) {
            j3Var.f148452d.Q6();
            return true;
        }
        if (i16 == 0 && z16) {
            j3Var.f148452d.Q6();
        }
        return true;
    }
}
