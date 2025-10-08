package com.tencent.mm.plugin.finder.live.widget;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f111848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var) {
        super(0);
        this.f111848d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        y92.f1 f1Var = (y92.f1) this.f111848d;
        f1Var.w().setFocusableInTouchMode(true);
        f1Var.w().requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) f1Var.f111732d.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(f1Var.w(), 0);
        }
        MMEditText mMEditText = f1Var.f433008n;
        if (mMEditText != null) {
            mMEditText.setSelection(f1Var.f433010p.length());
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("editText");
        throw null;
    }
}
