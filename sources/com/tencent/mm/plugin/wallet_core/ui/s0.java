package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes7.dex */
public class s0 implements com.tencent.mm.ui.tools.j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBankCardSelectUI f170573d;

    public s0(WalletBankCardSelectUI walletBankCardSelectUI) {
        this.f170573d = walletBankCardSelectUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        WalletBankCardSelectUI walletBankCardSelectUI = this.f170573d;
        walletBankCardSelectUI.isSearchMode = true;
        walletBankCardSelectUI.mBankCardSelectSortView.d(false);
        walletBankCardSelectUI.mBankCardSelectSortView.setMode(1);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        this.f170573d.mBankCardSelectSortView.a(str);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        WalletBankCardSelectUI walletBankCardSelectUI = this.f170573d;
        walletBankCardSelectUI.isSearchMode = false;
        walletBankCardSelectUI.hideVKB();
        walletBankCardSelectUI.mBankCardSelectSortView.d(true);
        walletBankCardSelectUI.mBankCardSelectSortView.setMode(0);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        this.f170573d.hideVKB();
        return false;
    }
}
