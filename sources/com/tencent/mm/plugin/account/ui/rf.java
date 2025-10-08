package com.tencent.mm.plugin.account.ui;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes.dex */
public class rf implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69805d;

    public rf(RegSetInfoUI regSetInfoUI) {
        this.f69805d = regSetInfoUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6 && i16 != 5) {
            return false;
        }
        RegSetInfoUI.K6(this.f69805d);
        return true;
    }
}
