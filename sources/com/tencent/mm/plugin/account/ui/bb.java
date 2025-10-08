package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class bb implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f69434d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69435e;

    public bb(MobileInputUI mobileInputUI, boolean[] zArr) {
        this.f69435e = mobileInputUI;
        this.f69434d = zArr;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f69435e.f69190s.setEnabled(true);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        boolean[] zArr = this.f69434d;
        boolean z16 = zArr[0];
        xc3.r rVar = xc3.r.INSTANCE;
        MobileInputUI mobileInputUI = this.f69435e;
        if (z16) {
            zArr[0] = false;
            int i19 = MobileInputUI.T;
            if (mobileInputUI.O6()) {
                rVar.ta("ie_reg_eu");
            }
            if (mobileInputUI.N6()) {
                rVar.ta("ie_login");
            }
        }
        int i26 = MobileInputUI.T;
        if (mobileInputUI.O6()) {
            rVar.w5("ie_reg_eu");
        }
        if (mobileInputUI.N6()) {
            rVar.w5("ie_login");
        }
    }
}
