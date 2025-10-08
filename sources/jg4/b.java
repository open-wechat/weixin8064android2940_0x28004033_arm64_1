package jg4;

import android.text.Editable;
import com.tencent.mm.plugin.wallet_payu.bind.ui.WalletPayUCardElementUI;

/* loaded from: classes10.dex */
public class b extends f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUCardElementUI f279844d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(WalletPayUCardElementUI walletPayUCardElementUI) {
        super(walletPayUCardElementUI, null);
        this.f279844d = walletPayUCardElementUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        WalletPayUCardElementUI walletPayUCardElementUI = this.f279844d;
        WalletPayUCardElementUI.L6(walletPayUCardElementUI, walletPayUCardElementUI.f171202g, editable);
    }
}
