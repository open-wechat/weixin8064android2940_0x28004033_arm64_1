package com.tencent.mm.plugin.address.ui;

import android.content.Context;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class l implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddrItemView f70202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f70203e;

    public l(AddrItemView addrItemView, Context context) {
        this.f70202d = addrItemView;
        this.f70203e = context;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 6) {
            return false;
        }
        MMEditText mMEditText = this.f70202d.f70040q;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText.clearFocus();
        Object systemService = this.f70203e.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(textView.getWindowToken(), 0);
        return true;
    }
}
