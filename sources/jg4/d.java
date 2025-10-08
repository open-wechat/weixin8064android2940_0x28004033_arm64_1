package jg4;

import android.text.Editable;
import com.tencent.mm.plugin.wallet_payu.bind.ui.WalletPayUCardElementUI;

/* loaded from: classes10.dex */
public class d extends f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUCardElementUI f279846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(WalletPayUCardElementUI walletPayUCardElementUI) {
        super(walletPayUCardElementUI, null);
        this.f279846d = walletPayUCardElementUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        WalletPayUCardElementUI walletPayUCardElementUI = this.f279846d;
        WalletPayUCardElementUI.L6(walletPayUCardElementUI, walletPayUCardElementUI.f171200e, editable);
    }
}
