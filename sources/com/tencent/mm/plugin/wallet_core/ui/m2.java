package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class m2 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.o f170453a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n2 f170454b;

    public m2(n2 n2Var, com.tencent.mm.ui.widget.picker.o oVar) {
        this.f170454b = n2Var;
        this.f170453a = oVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            if (i16 <= 0 || i17 <= 0 || i18 <= 0) {
                return;
            }
            n2 n2Var = this.f170454b;
            n2Var.f170471d.H.setText(String.format("%04d%02d%02d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)));
            WalletCardElementUI walletCardElementUI = n2Var.f170471d;
            walletCardElementUI.V1 = i16;
            walletCardElementUI.W1 = i17;
            walletCardElementUI.X1 = i18;
            walletCardElementUI.L6();
        }
        this.f170453a.b();
    }
}
