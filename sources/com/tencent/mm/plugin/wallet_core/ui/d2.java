package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class d2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCardElementUI f170201a;

    public d2(WalletCardElementUI walletCardElementUI) {
        this.f170201a = walletCardElementUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        this.f170201a.hideVKB();
        this.f170201a.hideTenpayKB();
        if (z16) {
            WalletCardElementUI walletCardElementUI = this.f170201a;
            int i16 = walletCardElementUI.f169873g2;
            if (i16 == -1) {
                return;
            }
            walletCardElementUI.f169875h2 = i16;
            int iIntValue = ((Integer) walletCardElementUI.X.a().get(this.f170201a.f169873g2)).intValue();
            WalletCardElementUI walletCardElementUI2 = this.f170201a;
            if (walletCardElementUI2.f169897v1 != iIntValue) {
                walletCardElementUI2.f169897v1 = iIntValue;
                walletCardElementUI2.f169865b2 = walletCardElementUI2.f169906z.getText();
                this.f170201a.f169906z.setText(((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.b(this.f170201a.getContext(), this.f170201a.f169897v1));
                WalletCardElementUI walletCardElementUI3 = this.f170201a;
                walletCardElementUI3.Q6(walletCardElementUI3.A, walletCardElementUI3.f169897v1);
                this.f170201a.A.d();
                this.f170201a.A.e();
                this.f170201a.T6(false);
            }
        }
        this.f170201a.f169873g2 = -1;
    }
}
