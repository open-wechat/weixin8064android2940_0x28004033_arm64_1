package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes10.dex */
public class q3 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168319d;

    public q3(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        this.f168319d = walletLqtPlanAddUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "click enter", null);
            this.f168319d.hideWcKb();
        }
        return true;
    }
}
