package com.tencent.mm.plugin.account.ui;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class wh implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleLoginUI f69935d;

    public wh(SimpleLoginUI simpleLoginUI) {
        this.f69935d = simpleLoginUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6 && i16 != 5) {
            return false;
        }
        int i17 = SimpleLoginUI.f69351w;
        this.f69935d.Q6();
        return true;
    }
}
