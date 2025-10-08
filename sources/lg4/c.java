package lg4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.wallet_payu.create.ui.WalletPayUStartOpenUI;

/* loaded from: classes10.dex */
public class c implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUStartOpenUI f298082d;

    public c(WalletPayUStartOpenUI walletPayUStartOpenUI) {
        this.f298082d = walletPayUStartOpenUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = WalletPayUStartOpenUI.f171216n;
        this.f298082d.L6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
