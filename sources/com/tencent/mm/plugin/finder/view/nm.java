package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class nm implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMEditText f124686d;

    /* renamed from: e */
    public final /* synthetic */ om f124687e;

    public nm(MMEditText mMEditText, om omVar) {
        this.f124686d = mMEditText;
        this.f124687e = omVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMEditText mMEditText = this.f124686d;
        mMEditText.requestFocus();
        mMEditText.setSelection(mMEditText.getText().length());
        ViewGroup viewGroup = this.f124687e.f124770f;
        Context context = viewGroup != null ? viewGroup.getContext() : null;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            Object systemService = mMActivity.getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(mMEditText, 0);
        }
    }
}
