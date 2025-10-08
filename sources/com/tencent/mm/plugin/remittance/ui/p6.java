package com.tencent.mm.plugin.remittance.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class p6 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceF2fLargeMoneyUI f148579d;

    public p6(RemittanceF2fLargeMoneyUI remittanceF2fLargeMoneyUI) {
        this.f148579d = remittanceF2fLargeMoneyUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        RemittanceF2fLargeMoneyUI remittanceF2fLargeMoneyUI = this.f148579d;
        double dF = com.tencent.mm.sdk.platformtools.x8.F(remittanceF2fLargeMoneyUI.f148101h.getText(), 0.0d);
        remittanceF2fLargeMoneyUI.f148111u = dF;
        if (dF <= 0.0d) {
            WcPayKeyboard wcPayKeyboard = remittanceF2fLargeMoneyUI.f148102i;
            if (wcPayKeyboard != null) {
                wcPayKeyboard.e(false);
                return;
            }
            return;
        }
        WcPayKeyboard wcPayKeyboard2 = remittanceF2fLargeMoneyUI.f148102i;
        if (wcPayKeyboard2 != null) {
            wcPayKeyboard2.e(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
