package xk3;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class a0 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ BankRemitBankcardInputUI f424453d;

    public a0(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        this.f424453d = bankRemitBankcardInputUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 5) {
            return false;
        }
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424453d;
        bankRemitBankcardInputUI.hideVKB();
        if (bankRemitBankcardInputUI.K) {
            return false;
        }
        x3.i(new z(this), 200L);
        return false;
    }
}
