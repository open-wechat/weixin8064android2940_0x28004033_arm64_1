package com.tencent.mm.plugin.finder.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class u3 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ FinderCreateContactUI f122137d;

    /* renamed from: e */
    public final /* synthetic */ int f122138e;

    /* renamed from: f */
    public final /* synthetic */ EditText f122139f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f122140g;

    /* renamed from: h */
    public final /* synthetic */ TextView f122141h;

    public u3(FinderCreateContactUI finderCreateContactUI, int i16, EditText editText, di5.l lVar, TextView textView) {
        this.f122137d = finderCreateContactUI;
        this.f122138e = i16;
        this.f122139f = editText;
        this.f122140g = lVar;
        this.f122141h = textView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        String string2;
        FinderCreateContactUI finderCreateContactUI = this.f122137d;
        int i16 = this.f122138e == 1 ? finderCreateContactUI.Y : finderCreateContactUI.Z;
        EditText editText = this.f122139f;
        a45.f fVarB = a45.f.b(editText);
        fVarB.f1004f = 1;
        fVarB.f1003e = i16;
        fVarB.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        fVarB.f999a = true;
        fVarB.d(new t3(this.f122141h, i16, finderCreateContactUI));
        Editable text = editText.getText();
        if (text == null || (string2 = text.toString()) == null || (string = wk5.n0.q0(string2).toString()) == null) {
            string = "";
        }
        this.f122140g.invoke(string);
        editText.setTextColor(is4.a.d(finderCreateContactUI, R.color.a0c));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
