package xf4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletPhoneInputView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class h1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WalletPhoneInputView f423066d;

    public h1(WalletPhoneInputView walletPhoneInputView) {
        this.f423066d = walletPhoneInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean zK0 = x8.K0(editable.toString());
        WalletPhoneInputView walletPhoneInputView = this.f423066d;
        if (zK0) {
            walletPhoneInputView.f170683d.setText("");
            walletPhoneInputView.f170683d.setContentTextColorRes(R.color.a0c);
            walletPhoneInputView.f170685f.setTextColor(walletPhoneInputView.getResources().getColor(R.color.a0c));
            return;
        }
        if (!walletPhoneInputView.f170691o) {
            m2.j("MicroMsg.WalletPhoneInputView", "manual pick don't search", null);
            walletPhoneInputView.f170683d.setContentTextColorRes(R.color.a0c);
            walletPhoneInputView.f170685f.setTextColor(walletPhoneInputView.getResources().getColor(R.color.a0c));
            walletPhoneInputView.f170691o = true;
            return;
        }
        cv0.a aVar = (cv0.a) ((HashMap) walletPhoneInputView.f170688i).get(editable.toString());
        editable.toString();
        if (aVar != null) {
            walletPhoneInputView.f170690n = aVar.f206379b;
            String str = aVar.f206380c;
            walletPhoneInputView.f170689m = str;
            walletPhoneInputView.f170683d.setText(str);
            walletPhoneInputView.f170683d.setContentTextColorRes(R.color.a0c);
            walletPhoneInputView.f170685f.setTextColor(walletPhoneInputView.getResources().getColor(R.color.a0c));
        } else {
            walletPhoneInputView.f170690n = "";
            walletPhoneInputView.f170689m = "";
            walletPhoneInputView.f170683d.setText(walletPhoneInputView.getContext().getString(R.string.kwl));
        }
        walletPhoneInputView.f170684e.getInputValidChangeListener().onInputValidChange(walletPhoneInputView.f170684e.n());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
