package com.tencent.mm.plugin.address.ui;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class k implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddrItemView f70196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f70197e;

    public k(AddrItemView addrItemView, Context context) {
        this.f70196d = addrItemView;
        this.f70197e = context;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        AddrItemView addrItemView = this.f70196d;
        MMEditText mMEditText = addrItemView.f70040q;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText.removeTextChangedListener(this);
        MMEditText mMEditText2 = addrItemView.f70040q;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        int selectionStart = mMEditText2.getSelectionStart();
        MMEditText mMEditText3 = addrItemView.f70040q;
        if (mMEditText3 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        int selectionEnd = mMEditText3.getSelectionEnd();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        MMEditText mMEditText4 = addrItemView.f70040q;
        if (mMEditText4 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        String string = mMEditText4.getText().toString();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this.f70197e, string);
        MMEditText mMEditText5 = addrItemView.f70040q;
        if (mMEditText5 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText5.setText(spannableStringI);
        MMEditText mMEditText6 = addrItemView.f70040q;
        if (mMEditText6 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        int length = mMEditText6.getText().length();
        if (selectionStart > length) {
            selectionStart = length;
        }
        if (selectionEnd > length) {
            selectionEnd = length;
        }
        MMEditText mMEditText7 = addrItemView.f70040q;
        if (mMEditText7 == null) {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
        mMEditText7.setSelection(selectionStart, selectionEnd);
        addrItemView.b(true);
        MMEditText mMEditText8 = addrItemView.f70040q;
        if (mMEditText8 != null) {
            mMEditText8.addTextChangedListener(this);
        } else {
            kotlin.jvm.internal.o.o("itemTextET");
            throw null;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
