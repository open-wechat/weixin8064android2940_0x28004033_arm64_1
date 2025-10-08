package xk3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;

/* loaded from: classes10.dex */
public class v implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424529d;

    public v(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        this.f424529d = bankRemitBankcardInputUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424529d;
        if (!z16) {
            bankRemitBankcardInputUI.f147172f.getInfoIv().setIconContentDescription(bankRemitBankcardInputUI.getString(R.string.aew));
        } else if (bankRemitBankcardInputUI.f147172f.getContentEt().getText() == null || bankRemitBankcardInputUI.f147172f.getContentEt().getText().length() <= 0) {
            bankRemitBankcardInputUI.f147172f.getInfoIv().setIconContentDescription(bankRemitBankcardInputUI.getString(R.string.aew));
        }
    }
}
