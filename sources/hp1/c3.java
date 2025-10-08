package hp1;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class c3 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f263881d;

    public c3(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        this.f263881d = walletCollectQrCodeSettingUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        double dF = x8.F(editable.toString(), 0.0d);
        WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI = this.f263881d;
        if (!walletCollectQrCodeSettingUI.f91010e.n() || dF < 0.01d) {
            walletCollectQrCodeSettingUI.f91014i.e(false);
        } else {
            walletCollectQrCodeSettingUI.f91014i.e(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
