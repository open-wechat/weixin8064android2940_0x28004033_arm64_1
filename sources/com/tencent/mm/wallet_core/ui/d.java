package com.tencent.mm.wallet_core.ui;

import android.text.method.NumberKeyListener;

/* loaded from: classes10.dex */
public class d extends NumberKeyListener {
    public d(EditHintView editHintView) {
    }

    @Override // android.text.method.NumberKeyListener
    public char[] getAcceptedChars() {
        return new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'};
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return 18;
    }
}
