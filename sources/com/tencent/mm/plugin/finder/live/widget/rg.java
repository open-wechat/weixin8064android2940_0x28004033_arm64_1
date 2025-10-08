package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes3.dex */
public final class rg implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ah f113054d;

    public rg(ah ahVar) {
        this.f113054d = ahVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFansModifyGiftWidget", "afterTextChanged " + ((Object) editable), null);
        String strValueOf = String.valueOf(editable);
        ah ahVar = this.f113054d;
        ahVar.B = strValueOf;
        ahVar.f111251n.setText(strValueOf);
        ahVar.f111250m.l("customText", ahVar.B);
        ahVar.f();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
