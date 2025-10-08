package com.tencent.mm.plugin.address.ui;

import android.widget.PopupWindow;
import android.widget.TextView;

/* loaded from: classes6.dex */
public class g0 implements PopupWindow.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f70176d;

    /* renamed from: e */
    public final /* synthetic */ CharSequence f70177e;

    public g0(h0 h0Var, TextView textView, CharSequence charSequence) {
        this.f70176d = textView;
        this.f70177e = charSequence;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f70176d.setText(this.f70177e);
    }
}
