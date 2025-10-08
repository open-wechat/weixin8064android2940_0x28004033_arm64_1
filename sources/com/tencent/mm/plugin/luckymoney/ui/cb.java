package com.tencent.mm.plugin.luckymoney.ui;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public final class cb implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138135d;

    public cb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138135d = luckyMoneyNewPrepareUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        WcPayKeyboard wcPayKeyboard;
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66 && (wcPayKeyboard = this.f138135d.U1) != null) {
            wcPayKeyboard.i();
        }
        return true;
    }
}
