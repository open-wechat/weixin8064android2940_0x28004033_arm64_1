package xk3;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class c0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424461d;

    public c0(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        this.f424461d = bankRemitBankcardInputUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f424461d.P = true;
        x3.i(new b0(this), 200L);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
