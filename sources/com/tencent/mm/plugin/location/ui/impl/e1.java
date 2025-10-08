package com.tencent.mm.plugin.location.ui.impl;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes13.dex */
public class e1 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136127d;

    public e1(w1 w1Var) {
        this.f136127d = w1Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (3 != i16) {
            return false;
        }
        v1 v1Var = v1.COLLAPSED;
        w1 w1Var = this.f136127d;
        w1Var.y(v1Var);
        w1Var.L1 = true;
        return false;
    }
}
