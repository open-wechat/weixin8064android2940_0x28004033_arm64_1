package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class l3 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a */
    public final /* synthetic */ m3 f169395a;

    public l3(m3 m3Var) {
        this.f169395a = m3Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public void onResult(boolean z16, int i16, int i17, int i18) {
        m3 m3Var = this.f169395a;
        if (z16) {
            if (i16 == 1) {
                String str = String.format("%04d/%02d/%02d", 9999, 12, 31);
                WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = m3Var.f169401d;
                wcPayRealnameVerifyIdInputUI.M = 9999;
                wcPayRealnameVerifyIdInputUI.N = 12;
                wcPayRealnameVerifyIdInputUI.P = 31;
                wcPayRealnameVerifyIdInputUI.B.f169453t.setValue(str);
            } else {
                String str2 = String.format("%04d/%02d/%02d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
                WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI2 = m3Var.f169401d;
                wcPayRealnameVerifyIdInputUI2.M = i16;
                wcPayRealnameVerifyIdInputUI2.N = i17;
                wcPayRealnameVerifyIdInputUI2.P = i18;
                wcPayRealnameVerifyIdInputUI2.B.f169453t.setValue(str2);
            }
        }
        m3Var.f169401d.f169278x.b();
    }
}
