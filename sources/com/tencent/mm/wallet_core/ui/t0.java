package com.tencent.mm.wallet_core.ui;

import android.widget.EditText;

/* loaded from: classes7.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f200876d;

    public t0(WalletBaseUI walletBaseUI, EditText editText) {
        this.f200876d = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditText editText = this.f200876d;
        if (editText.findFocus() == null) {
            editText.requestFocus();
        }
    }
}
