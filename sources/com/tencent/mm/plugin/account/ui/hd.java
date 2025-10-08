package com.tencent.mm.plugin.account.ui;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class hd implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileVerifyUI f69585d;

    public hd(MobileVerifyUI mobileVerifyUI) {
        this.f69585d = mobileVerifyUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6 && i16 != 5) {
            return false;
        }
        int i17 = MobileVerifyUI.C;
        this.f69585d.L6();
        return true;
    }
}
