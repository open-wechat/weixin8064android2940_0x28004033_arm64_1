package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class v1 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.o f170629a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w1 f170630b;

    public v1(w1 w1Var, com.tencent.mm.ui.widget.picker.o oVar) {
        this.f170630b = w1Var;
        this.f170629a = oVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            w1 w1Var = this.f170630b;
            w1Var.f170725d.f169863J.setText(String.format("%04d%02d%02d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)));
            WalletCardElementUI walletCardElementUI = w1Var.f170725d;
            walletCardElementUI.Y1 = i16;
            walletCardElementUI.Z1 = i17;
            walletCardElementUI.f169864a2 = i18;
            walletCardElementUI.L6();
        }
        this.f170629a.b();
    }
}
