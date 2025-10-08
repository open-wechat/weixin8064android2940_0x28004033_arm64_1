package com.tencent.mm.plugin.finder.feed.ui;

import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class r9 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDelManagerUI f104688d;

    public r9(FinderLiveDelManagerUI finderLiveDelManagerUI) {
        this.f104688d = finderLiveDelManagerUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        Editable editableText;
        FinderLiveDelManagerUI finderLiveDelManagerUI = this.f104688d;
        if (z16) {
            Object systemService = finderLiveDelManagerUI.getContext().getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(finderLiveDelManagerUI.f103568f, 2);
        }
        od2.f3 f3Var = finderLiveDelManagerUI.f103567e;
        MMEditText mMEditText = finderLiveDelManagerUI.f103568f;
        f3Var.w(String.valueOf((mMEditText == null || (editableText = mMEditText.getEditableText()) == null) ? null : wk5.n0.q0(editableText)));
    }
}
