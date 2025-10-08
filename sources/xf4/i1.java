package xf4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletPhoneInputView;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class i1 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPhoneInputView f423072d;

    public i1(WalletPhoneInputView walletPhoneInputView) {
        this.f423072d = walletPhoneInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (z16) {
            return;
        }
        WalletPhoneInputView walletPhoneInputView = this.f423072d;
        if (((cv0.a) ((HashMap) walletPhoneInputView.f170688i).get(walletPhoneInputView.f170685f.getText().toString())) == null) {
            walletPhoneInputView.f170683d.setContentTextColorRes(R.color.a31);
            walletPhoneInputView.f170685f.setTextColor(walletPhoneInputView.getResources().getColor(R.color.a31));
        } else {
            walletPhoneInputView.f170683d.setContentTextColorRes(R.color.a0c);
            walletPhoneInputView.f170685f.setTextColor(walletPhoneInputView.getResources().getColor(R.color.a0c));
        }
    }
}
