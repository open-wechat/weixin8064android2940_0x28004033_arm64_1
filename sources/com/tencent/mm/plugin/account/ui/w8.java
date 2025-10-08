package com.tencent.mm.plugin.account.ui;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes6.dex */
public final class w8 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMLoginVerifyPwdUI f69926d;

    public w8(MMLoginVerifyPwdUI mMLoginVerifyPwdUI) {
        this.f69926d = mMLoginVerifyPwdUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 5 && i16 != 6) {
            return false;
        }
        MMLoginVerifyPwdUI.Q6(this.f69926d);
        return true;
    }
}
