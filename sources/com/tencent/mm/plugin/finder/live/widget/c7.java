package com.tencent.mm.plugin.finder.live.widget;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class c7 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ h7 f111415d;

    public c7(h7 h7Var) {
        this.f111415d = h7Var;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6) {
            return false;
        }
        h7 h7Var = this.f111415d;
        h7Var.T(h7Var.K);
        return false;
    }
}
