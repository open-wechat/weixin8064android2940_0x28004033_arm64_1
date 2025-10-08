package com.tencent.mm.plugin.remittance.mobile.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class a1 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileRemittanceUI f147331d;

    public a1(MobileRemittanceUI mobileRemittanceUI) {
        this.f147331d = mobileRemittanceUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        double dF = x8.F(editable.toString(), 0.0d);
        MobileRemittanceUI mobileRemittanceUI = this.f147331d;
        if (!mobileRemittanceUI.F.n() || dF < 0.01d) {
            mobileRemittanceUI.f147322x.e(false);
        } else {
            mobileRemittanceUI.f147322x.e(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
