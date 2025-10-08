package com.tencent.mm.ui.tools;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

/* loaded from: classes12.dex */
public class f implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActionBarSearchView f197111d;

    public f(ActionBarSearchView actionBarSearchView) {
        this.f197111d = actionBarSearchView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        j7 j7Var;
        EditText editText;
        String str;
        String str2;
        int i19 = ActionBarSearchView.f196738u;
        ActionBarSearchView actionBarSearchView = this.f197111d;
        actionBarSearchView.l();
        zb zbVar = actionBarSearchView.f196744i;
        if (zbVar.f197577e && (editText = (EditText) zbVar.f197574b.get()) != null && (((charSequence != null && charSequence.toString() != null && charSequence.toString().length() != 0) || ((str = zbVar.f197576d) != null && str.length() != 0)) && ((str2 = zbVar.f197576d) == null || charSequence == null || !str2.equals(charSequence.toString())))) {
            String string = charSequence != null ? charSequence.toString() : "";
            zbVar.f197576d = string;
            zbVar.f197573a = zb.a(string, zbVar.f197575c);
            zb.b(editText, zbVar.f197575c);
        }
        o oVar = actionBarSearchView.f196746n;
        if (oVar != null) {
            String string2 = charSequence != null ? charSequence.toString() : "";
            k7 k7Var = ((x6) oVar).f197507a;
            if (k7Var.f197210c && (j7Var = k7Var.f197216i) != null) {
                j7Var.P4(string2);
            }
        }
    }
}
