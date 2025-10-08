package com.tencent.mm.plugin.finder.feed.ui;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes3.dex */
public final class q9 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDelManagerUI f104656d;

    public q9(FinderLiveDelManagerUI finderLiveDelManagerUI) {
        this.f104656d = finderLiveDelManagerUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.f104656d.f103567e.w(String.valueOf(editable != null ? wk5.n0.q0(editable) : null));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
