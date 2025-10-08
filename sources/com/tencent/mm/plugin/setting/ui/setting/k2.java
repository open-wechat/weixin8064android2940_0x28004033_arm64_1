package com.tencent.mm.plugin.setting.ui.setting;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* loaded from: classes.dex */
public class k2 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public int f151724d = 60;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f151725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditSignatureUI f151726f;

    public k2(EditSignatureUI editSignatureUI, String str) {
        this.f151726f = editSignatureUI;
        this.f151725e = str;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean z16 = !editable.toString().equals(this.f151725e);
        EditSignatureUI editSignatureUI = this.f151726f;
        editSignatureUI.enableOptionMenu(z16);
        int iB = com.tencent.mm.ui.tools.q3.b(60, editable.toString());
        this.f151724d = iB;
        if (iB < 0) {
            this.f151724d = 0;
        }
        TextView textView = editSignatureUI.f150770f;
        if (textView != null) {
            textView.setText("" + (this.f151724d / 2));
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
