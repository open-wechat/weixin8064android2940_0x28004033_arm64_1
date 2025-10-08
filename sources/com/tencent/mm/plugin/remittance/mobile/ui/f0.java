package com.tencent.mm.plugin.remittance.mobile.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes10.dex */
public class f0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MobileRemitNumberInputUI f147357d;

    public f0(MobileRemitNumberInputUI mobileRemitNumberInputUI) {
        this.f147357d = mobileRemitNumberInputUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        MobileRemitNumberInputUI mobileRemitNumberInputUI = this.f147357d;
        if (mobileRemitNumberInputUI.f147273n.getInputLength() > 0) {
            mobileRemitNumberInputUI.f147274o.setEnabled(true);
        } else {
            mobileRemitNumberInputUI.f147274o.setEnabled(false);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
