package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class j3 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.o f169381a;

    /* renamed from: b */
    public final /* synthetic */ k3 f169382b;

    public j3(k3 k3Var, com.tencent.mm.ui.widget.picker.o oVar) {
        this.f169382b = k3Var;
        this.f169381a = oVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            String str = String.format("%04d/%02d/%02d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
            WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169382b.f169387d;
            wcPayRealnameVerifyIdInputUI.f169261J = i16;
            wcPayRealnameVerifyIdInputUI.K = i17;
            wcPayRealnameVerifyIdInputUI.L = i18;
            wcPayRealnameVerifyIdInputUI.B.f169452s.setValue(str);
        }
        this.f169381a.b();
    }
}
