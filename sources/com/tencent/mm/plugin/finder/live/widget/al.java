package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes3.dex */
public final class al implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ kl f111267d;

    public al(kl klVar) {
        this.f111267d = klVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        kl klVar = this.f111267d;
        Editable text = klVar.f112333o.getText();
        String string = text != null ? text.toString() : null;
        if (string == null || string.length() == 0) {
            klVar.f112332n.setVisibility(8);
        } else {
            klVar.f112332n.setVisibility(0);
        }
        if (string == null) {
            string = "";
        }
        klVar.f112343y = string;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
