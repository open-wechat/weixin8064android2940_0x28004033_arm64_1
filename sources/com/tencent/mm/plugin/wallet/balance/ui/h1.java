package com.tencent.mm.plugin.wallet.balance.ui;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class h1 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f167869d;

    public h1(WalletBalanceSaveUI walletBalanceSaveUI, View.OnClickListener onClickListener) {
        this.f167869d = onClickListener;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
            this.f167869d.onClick(null);
        }
        return true;
    }
}
