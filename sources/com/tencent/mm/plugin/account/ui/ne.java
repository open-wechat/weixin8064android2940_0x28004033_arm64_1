package com.tencent.mm.plugin.account.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes13.dex */
public class ne implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f69720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69721e;

    public ne(RegByMobileRegAIOUI regByMobileRegAIOUI, boolean[] zArr) {
        this.f69721e = regByMobileRegAIOUI;
        this.f69720d = zArr;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = RegByMobileRegAIOUI.X;
        this.f69721e.M6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        boolean[] zArr = this.f69720d;
        boolean z16 = zArr[0];
        xc3.r rVar = xc3.r.INSTANCE;
        if (z16) {
            zArr[0] = false;
            rVar.ta("ie_reg");
        }
        rVar.w5("ie_reg");
    }
}
