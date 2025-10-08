package com.tencent.mm.plugin.finder.uniComments;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes3.dex */
public final class b4 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ UniCommentFooter f122433d;

    public b4(UniCommentFooter uniCommentFooter) {
        this.f122433d = uniCommentFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        UniCommentFooter uniCommentFooter = this.f122433d;
        uniCommentFooter.getEditText().postDelayed(new a4(uniCommentFooter), 160L);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
