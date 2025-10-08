package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class d2 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.o f169339a;

    /* renamed from: b */
    public final /* synthetic */ e2 f169340b;

    public d2(e2 e2Var, com.tencent.mm.ui.widget.picker.o oVar) {
        this.f169340b = e2Var;
        this.f169339a = oVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            String str = String.format("%04d/%02d/%02d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
            WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169340b.f169350d;
            wcPayRealnameVerifyIdInputUI.Q = i16;
            wcPayRealnameVerifyIdInputUI.R = i17;
            wcPayRealnameVerifyIdInputUI.S = i18;
            wcPayRealnameVerifyIdInputUI.B.f169455v.setValue(str);
        }
        this.f169339a.b();
    }
}
