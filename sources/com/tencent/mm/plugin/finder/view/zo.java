package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class zo implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EditText f125441d;

    /* renamed from: e */
    public final /* synthetic */ ap f125442e;

    public zo(EditText editText, ap apVar) {
        this.f125441d = editText;
        this.f125442e = apVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText = this.f125441d;
        editText.requestFocus();
        editText.setSelection(editText.getText().length());
        ap apVar = this.f125442e;
        ViewGroup viewGroup = apVar.f123828g;
        Context context = viewGroup != null ? viewGroup.getContext() : null;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            Object systemService = mMActivity.getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            boolean zShowSoftInput = ((InputMethodManager) systemService).showSoftInput(editText, 0);
            com.tencent.mm.sdk.platformtools.m2.j(apVar.f123827f, "showSoftInput result:" + zShowSoftInput, null);
        }
    }
}
