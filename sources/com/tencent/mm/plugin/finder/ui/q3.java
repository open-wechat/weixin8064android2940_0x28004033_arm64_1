package com.tencent.mm.plugin.finder.ui;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;

/* loaded from: classes6.dex */
public final class q3 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f121993d;

    public q3(EditText editText) {
        this.f121993d = editText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (5 != i16) {
            return false;
        }
        this.f121993d.clearFocus();
        return false;
    }
}
