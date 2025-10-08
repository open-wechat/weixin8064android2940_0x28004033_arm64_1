package com.tencent.mm.plugin.account.ui;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class d5 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69471d;

    public d5(LoginIndepPass loginIndepPass) {
        this.f69471d = loginIndepPass;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6 && i16 != 5) {
            return false;
        }
        int i17 = LoginIndepPass.f69089u;
        this.f69471d.K6();
        return true;
    }
}
