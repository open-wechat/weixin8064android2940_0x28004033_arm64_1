package com.tencent.mm.plugin.account.ui;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes.dex */
public class db implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69478d;

    public db(MobileInputUI mobileInputUI) {
        this.f69478d = mobileInputUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 == 6 || i16 == 5) {
            return this.f69478d.L6();
        }
        return false;
    }
}
