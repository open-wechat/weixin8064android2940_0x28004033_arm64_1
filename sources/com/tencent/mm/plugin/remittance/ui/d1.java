package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class d1 implements tw4.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f148353a;

    public d1(i1 i1Var) {
        this.f148353a = i1Var;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(charSequence.toString());
        i1 i1Var = this.f148353a;
        if (zK0) {
            RemittanceBaseUI remittanceBaseUI = i1Var.f148443d;
            remittanceBaseUI.I = null;
            RemittanceBaseUI.M6(remittanceBaseUI);
            return true;
        }
        i1Var.f148443d.I = charSequence.toString();
        RemittanceBaseUI.M6(i1Var.f148443d);
        return true;
    }
}
