package com.tencent.mm.plugin.address.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class i2 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WalletAddAddressUI f70188d;

    public i2(WalletAddAddressUI walletAddAddressUI) {
        this.f70188d = walletAddAddressUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable == null) {
            return;
        }
        WalletAddAddressUI walletAddAddressUI = this.f70188d;
        TextView textView = walletAddAddressUI.f70108u;
        if (textView == null) {
            kotlin.jvm.internal.o.o("addrCaptureClearTV");
            throw null;
        }
        textView.setVisibility(editable.length() > 0 ? 0 : 8);
        TextView textView2 = walletAddAddressUI.f70109v;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("addrCaptureRecognizeTV");
            throw null;
        }
        textView2.setVisibility(editable.length() > 0 ? 0 : 8);
        TextView textView3 = walletAddAddressUI.f70110w;
        if (textView3 != null) {
            textView3.setVisibility(editable.length() == 0 ? 0 : 8);
        } else {
            kotlin.jvm.internal.o.o("addrCapturePasteRecognizeTV");
            throw null;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
